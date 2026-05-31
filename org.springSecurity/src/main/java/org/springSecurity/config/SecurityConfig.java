package org.springSecurity.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class SecurityConfig {

	@Bean
	public UserDetailsService userDetailsService()
	{
		InMemoryUserDetailsManager usd=new InMemoryUserDetailsManager();
		UserDetails ar = User.withUsername("Sunny").password("123").authorities("read").build();
		usd.createUser(ar);
		return usd;
	}
	
	@Bean
	public PasswordEncoder getIns() 
	{
		//PasswordEncoder
		return NoOpPasswordEncoder.getInstance();
	}
}


