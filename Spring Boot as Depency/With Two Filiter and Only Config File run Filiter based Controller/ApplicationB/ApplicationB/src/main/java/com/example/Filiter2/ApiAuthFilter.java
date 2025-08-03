package com.example.Filiter2;

import java.io.IOException;

///import javax.servlet.FilterChain;
//import javax.servlet.ServletException;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.BadCredentialsException;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;


@Component

public class ApiAuthFilter extends OncePerRequestFilter {


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        System.out.println( " in the Filiter of Spring Controller B ");
               final String AUTHENTICATION = request.getHeader("passYN");
    System.out.println( " passYN "+AUTHENTICATION);
    ///    filterChain.doFilter(request, response);


        if ( AUTHENTICATION.equalsIgnoreCase("B"))
        {
            System.out.println( " in the Filiter Enter Conditon B ");
            filterChain.doFilter(request, response);

        }
        else
            System.out.println( " in  ELSE");
   return ;
 //       filterChain.doFilter(request, response);

    }

    /// apply context to this expired user token to be able to reach to reflesh
    /// token APi

}
