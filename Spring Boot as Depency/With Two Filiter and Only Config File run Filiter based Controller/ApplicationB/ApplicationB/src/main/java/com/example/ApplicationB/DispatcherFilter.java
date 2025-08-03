//package com.example.ApplicationB;
//import com.example.Filiter2.ApiAuthFilter;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//public class DispatcherFilter extends OncePerRequestFilter {
//
//    private final ApiAuthFilter filterA;
//
//    public DispatcherFilter(ApiAuthFilter filterA) {
//        this.filterA = filterA;
//    }
//    // private final ApiAuthFilter2 filterB;
//
////    public DispatcherFilter(ApiAuthFilter filterA, ApiAuthFilter2 filterB) {
////        this.filterA = filterA;
////        //this.filterB = filterB;
////    }
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//        // Business logic to determine which filter to invoke
//        System.out.println("In the Filter of OncePerRequestFilter");
//        final String AUTHENTICATION = request.getHeader("passYN");
//        filterA.doFilter(request, response, filterChain);
////        if (AUTHENTICATION != null && AUTHENTICATION.equalsIgnoreCase("B")) {
////            System.out.println("In the Filter of Will Go to be filterA ");
////            filterA.doFilter(request, response, filterChain);
////        } else {
////            System.out.println("In Else If  the Filter of Will Go to  filterB ");
////            filterB.doFilter(request, response, filterChain);
////        }
//    }
//}