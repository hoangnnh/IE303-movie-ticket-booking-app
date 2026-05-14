package com.ie303.moviebooking.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // Disable CSRF because we will use REST API calls from React
            .csrf(csrf -> csrf.disable()) 
            
            // Configure which endpoints need a login and which are public
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/movies/**", "/api/showtimes/**", "/api/auth/**").permitAll() // Open to everyone
                .anyRequest().authenticated() // Everything else (like buying tickets) needs login
            );
            
        return http.build();
    }
}