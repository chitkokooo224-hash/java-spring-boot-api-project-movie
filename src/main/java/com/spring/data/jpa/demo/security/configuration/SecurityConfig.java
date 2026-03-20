package com.spring.data.jpa.demo.security.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.spring.data.jpa.demo.security.util.JwtAuthFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	JwtAuthFilter jwtAuthFilter;
	
	private static final String [] AUTH_WHITELIST = {
			"/api/auth/login",
			"/api/auth/hello",
			"/api/auth/register"
	};

    @SuppressWarnings({ "deprecation", "removal" })
	@Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		/*http.authorizeHttpRequests(
				(requests) -> requests.requestMatchers("/","/api/movies")
				.permitAll()
				.requestMatchers("/api/movies/**")
				.hasRole("ADMIN")
				.anyRequest().authenticated()
				)
		.formLogin((form)->form.permitAll())
		.logout((logout)->logout.permitAll());*/
    	
    	http.csrf(AbstractHttpConfigurer::disable)
    		.authorizeRequests(authorizeRequests -> 
    			authorizeRequests.requestMatchers(AUTH_WHITELIST)
    				.permitAll()
    				.anyRequest().authenticated()
    				)
    		.sessionManagement(sessionManager -> sessionManager.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
    		.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}

    /*@SuppressWarnings("deprecation")
    @Bean
    UserDetailsService userDetailsService() {
		UserDetails user = User.withDefaultPasswordEncoder()
				.username("user")
				.password("user")
				.roles("USER")
				.username("admin")
				.password("admin")
				.roles("ADMIN")
				.build();
		
		return new InMemoryUserDetailsManager(user);
	}*/

	@SuppressWarnings("deprecation")
	@Bean
	AuthenticationManager authenticationManager(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
		
		DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
		
		authenticationProvider.setUserDetailsService(userDetailsService);
		authenticationProvider.setPasswordEncoder(passwordEncoder);
		
		return new ProviderManager(authenticationProvider);
	}
    
    @Bean
    PasswordEncoder passwordEncoder() {
    	return new BCryptPasswordEncoder();
    }
}