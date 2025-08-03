package com.example.ApplicationB;

import com.example.Filiter.ApiAuthFilter2;
import com.example.Filiter2.ApiAuthFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;


@Configuration
@Component
public class FilterConfig {



        @Bean
        public FilterRegistrationBean<ApiAuthFilter> filterA() {
            FilterRegistrationBean<ApiAuthFilter> registrationBean = new FilterRegistrationBean<>();
            registrationBean.setFilter(new ApiAuthFilter());
            registrationBean.addUrlPatterns("/ControllerB/*");
            registrationBean.setOrder(1); // Set a higher order value for filterA
            return registrationBean;
        }

        @Bean
        public FilterRegistrationBean<ApiAuthFilter2> filterB() {
            FilterRegistrationBean<ApiAuthFilter2> registrationBean = new FilterRegistrationBean<>();
            registrationBean.setFilter(new ApiAuthFilter2());
            registrationBean.addUrlPatterns("/ControllerA/*");
            registrationBean.setOrder(2); // Set a lower order value for filterB
            return registrationBean;
        }
    }

