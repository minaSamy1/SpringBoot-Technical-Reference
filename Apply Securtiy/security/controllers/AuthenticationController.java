package eg.com.allianz.security.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import eg.com.allianz.security.models.UserAuthRequest;
import eg.com.allianz.security.models.UserAuthResponse;
import eg.com.allianz.security.services.AppUserDetailsService;
import eg.com.allianz.security.utils.JWTUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;


@Api(description = "Endpoints for authentication.",
tags = {"Authentication"})
@CrossOrigin(origins = "*", allowedHeaders = "*" ,maxAge = 36000)
@RestController
public class AuthenticationController {
	@Autowired
	AuthenticationManager authenticationManager;

	@Autowired
	JWTUtil jwtUtil;

	@Autowired
	AppUserDetailsService appUserDetailsService;
	
	@ApiOperation(value = "Generate token for authentication")
	@RequestMapping(value = "/authentication", method = RequestMethod.POST)
	public ResponseEntity<?> authenticate() throws Exception {
		// 1 - make spring security authentication process
		try {
			System.out.println(" userAuthRequest ");

			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken("Allianz",
					"AllianzDT*"));
		} catch (BadCredentialsException e) {
			throw new Exception("Invalid Authentication", e);
		}
		
		// 2 - get authorized user details
		final UserDetails userDetails = appUserDetailsService.loadUserByUsername("Allianz");
		
	
		// 3 - generate token using JWTUtil.java
		final String JWT_TOKEN = jwtUtil.generateJWTToken(userDetails);
	
		// 4 - return JSON object contain the JWT token
		return ResponseEntity.ok(new UserAuthResponse(JWT_TOKEN));
	}
	
	
	public String authenticateLogin() throws Exception {
		// 1 - make spring security authentication process
		try {
			System.out.println(" userAuthRequest ");

			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken("Allianz",
					"AllianzDT*"));
		} catch (BadCredentialsException e) {
			throw new Exception("Invalid Authentication", e);
		}
		System.out.println(" userAuthRequest 22222 ");
		// 2 - get authorized user details
		final UserDetails userDetails = appUserDetailsService.loadUserByUsername("Allianz");
		
		System.out.println(" userAuthRequest 44444");
		// 3 - generate token using JWTUtil.java
		final String JWT_TOKEN = jwtUtil.generateJWTToken(userDetails);
		System.out.println(" userAuthRequest 555");
		// 4 - return JSON object contain the JWT token
		return JWT_TOKEN;
	}
}
