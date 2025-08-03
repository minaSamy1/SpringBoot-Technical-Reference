package eg.com.allianz.security.config;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import eg.com.allianz.security.filters.ApiAuthFilter;
import eg.com.allianz.security.services.AppUserDetailsService;

@EnableWebSecurity
public class SecurityConfigurer extends WebSecurityConfigurerAdapter {
	@Autowired
	AppUserDetailsService appUserDetailsService;

	@Autowired
	ApiAuthFilter apiAuthFilter;
	 private static final String[] AUTH_WHITELIST = {

	            // -- swagger ui
	            "/swagger-resources/**",
	            "/swagger-ui.html",
	            "/login/**",
	            "/v2/api-docs",
	            "/webjars/**",
	            "/swagger-ui/*",
	            "/Policies/*",
	            "/profile/*",
	            "/Investment/*",
	            "/Registeration/*",
	            "/swagger-ui/",
	            "/Messages/*"
//	            ,
//	            "/operation/getAddress",
//	            "/operation/createQuickOffer"
	    };
	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
		auth.userDetailsService(appUserDetailsService);
	}
	
	/**
	 * Due to incompatible update with AuthenticationManager so it is necessary to override authenticationManagerBean
	 * and define it as bean 
	 */
	@Override
	@Bean
	public AuthenticationManager authenticationManagerBean() throws Exception {
		return super.authenticationManagerBean();
	}

	@Override
	protected void configure(HttpSecurity http) throws Exception {
		// Cross-site Request Forgery
		// disable request block for authentication api
		// and store no data in the session (RESI is stateless arch)

		http.csrf().disable().authorizeRequests() 
		.antMatchers("/authentication").permitAll()
		.antMatchers("/login/**").permitAll()
		.antMatchers("/Messages/*").permitAll()
		.antMatchers(AUTH_WHITELIST).permitAll()
//	.antMatchers("/login/authentication").permitAll()
//	.antMatchers("/login/test").permitAll()
//	///.antMatchers("/Policies/**").permitAll()
		.anyRequest()
		.authenticated()
		.and().sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);
		http.cors();
		// to execute apiFilter before UsernamePasswordAuthenticationFilter Spring
		// security filter
		http.addFilterBefore(apiAuthFilter, UsernamePasswordAuthenticationFilter.class);
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return NoOpPasswordEncoder.getInstance();
	}
}
