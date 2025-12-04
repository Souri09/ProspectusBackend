package com.sesame.prospection.security;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration

public class SecurityConfig {
    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // utilisé dans AuthenticationService
    }
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> {}) // active CORS
                .csrf(csrf -> csrf.disable()) // désactive CSRF
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/authenticate","/refresh","/addClient","/getClient","/getCollab").permitAll() // accès libre au login
                        /*.requestMatchers("/addClient").hasRole("ADMIN") // accès réservé aux admins*/
                        .anyRequest().authenticated() // toutes les autres requêtes authentifiées
                )
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // pas de session
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class); // ✅ ICI
        /*.httpBasic(httpBasic -> httpBasic.disable());*/  // désactive HTTP Basic de façon correcte

        return http.build();
    }

}