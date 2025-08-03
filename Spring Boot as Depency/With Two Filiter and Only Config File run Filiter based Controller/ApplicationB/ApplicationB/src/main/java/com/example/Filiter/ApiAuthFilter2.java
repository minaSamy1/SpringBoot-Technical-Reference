package com.example.Filiter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;


@Component
public class ApiAuthFilter2 extends OncePerRequestFilter {


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        System.out.println( " in the Filiter of Spring Controller A");
               final String AUTHENTICATION = request.getHeader("passYN");
    System.out.println( " passYN "+AUTHENTICATION);
    ///    filterChain.doFilter(request, response);


        if ( AUTHENTICATION.equalsIgnoreCase("A"))
        {
            filterChain.doFilter(request, response);

        }
        else
            return ;

 //       filterChain.doFilter(request, response);

    }

    /// apply context to this expired user token to be able to reach to reflesh
    /// token APi

}
