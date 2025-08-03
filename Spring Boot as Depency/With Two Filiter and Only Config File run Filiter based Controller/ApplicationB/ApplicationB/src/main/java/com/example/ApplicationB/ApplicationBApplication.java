package com.example.ApplicationB;

import com.example.Filiter2.ApiAuthFilter;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ApplicationBApplication {
	public static void main(String[] args) {
		SpringApplication.run(ApplicationBApplication.class, args);
	}


//		@Bean
//		public FilterRegistrationBean<DispatcherFilter> dispatcherFilterRegistration(ApiAuthFilter filterA, ApiAuthFilter2 filterB) {
//			FilterRegistrationBean<DispatcherFilter> registrationBean = new FilterRegistrationBean<>();
//			registrationBean.setFilter(new DispatcherFilter(filterA, filterB));
//			registrationBean.addUrlPatterns("/*");
//			return registrationBean;
//		}
//	}

//	@Bean
//	public FilterRegistrationBean<DispatcherFilter> dispatcherFilterRegistration(ApiAuthFilter filterA) {
//		FilterRegistrationBean<DispatcherFilter> registrationBean = new FilterRegistrationBean<>();
//		registrationBean.setFilter(new DispatcherFilter(filterA));
//		registrationBean.addUrlPatterns("/*");
//		registrationBean.setOrder(0); // Set the order value for the DispatcherFilter
//		return registrationBean;
//	}

}


	// Register FilterA and FilterB as before

	// Application configuration and main method

//	}


