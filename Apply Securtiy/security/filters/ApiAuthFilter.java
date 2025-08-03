package eg.com.allianz.security.filters;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import eg.com.allianz.security.services.AppUserDetailsService;
import eg.com.allianz.security.utils.JWTUtil;
@Component
public class ApiAuthFilter extends OncePerRequestFilter {
	@Autowired
	AppUserDetailsService appUserDetailService;
	@Autowired
	JWTUtil jwtUtil;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// get Authentication attribute from http header
		final String AUTHENTICATION = request.getHeader("Authorization");
//		 response.setHeader("Access-Control-Allow-Origin", request.getHeader("Origin"));
//		    response.setHeader("Access-Control-Allow-Credentials", "true");
//		    response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS, DELETE");
//		    response.setHeader("Access-Control-Max-Age", "3600");
//		    response.setHeader("Access-Control-Allow-Headers", "Content-Type, Accept, X-Requested-With, remember-me");
		// check authentication contain jwt token
		if (AUTHENTICATION != null && AUTHENTICATION.startsWith("Bearer ")) {
			String jwt = AUTHENTICATION.substring(7);
			String username = jwtUtil.extractUsername(jwt);
			System.out.print(" >>>>  hold user name "+username);
			// hold security context and do validation programmatically
			if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
				UserDetails userDetails = appUserDetailService.loadUserByUsername(username);
				if (jwtUtil.validateJWTToken(jwt, userDetails)) {
					UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(
							userDetails, null, userDetails.getAuthorities());
					usernamePasswordAuthenticationToken
							.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
					SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
				}
			}
		}
		// continue chain
		filterChain.doFilter(request, response);
	}
}
