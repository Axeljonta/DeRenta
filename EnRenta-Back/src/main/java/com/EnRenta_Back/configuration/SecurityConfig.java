package com.EnRenta_Back.configuration;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpMethod;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // 1. Endpoints públicos (lectura y autenticación)
                        .requestMatchers(HttpMethod.GET, "/cars/**", "/categories/**", "/features/**", "/reviews/car/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/users/login", "/users/register", "/users/resend-confirmation").permitAll()

                        // 2. Endpoints exclusivos de ADMIN
                        .requestMatchers(HttpMethod.POST, "/cars/**", "/categories/**", "/features/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/cars/**", "/categories/**", "/features/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/cars/**", "/categories/**", "/features/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/users/allUsers").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/users/*/role").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/users/**").hasRole("ADMIN")

                        // 3. Endpoints exclusivos de USER (bloquea al ADMIN de reservar y puntuar)
                        .requestMatchers(HttpMethod.POST, "/reservations/**", "/reviews/**").hasRole("USER")
                        .requestMatchers(HttpMethod.GET, "/reservations/user/**").hasRole("USER")

                        // 4. Cualquier otra operación requiere estar autenticado
                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost:5173", "http://192.168.1.16:5173"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("Authorization", "Content-Type"));
        configuration.setAllowCredentials(false);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}