
package com.skillspring.security;

import com.skillspring.repo.UserRepo;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
class UserDetailsLoader implements UserDetailsService {

    final UserRepo users;

    UserDetailsLoader(UserRepo u) {
        users = u;
    }

    public UserDetails loadUserByUsername(String email) {
        var u = users.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Unknown user"));

        return User.withUsername(u.email)
                .password(u.password)
                .roles(u.role)
                .build();
    }
}

@Component
class JwtFilter extends OncePerRequestFilter {

    final JwtService jwt;
    final UserDetailsLoader loader;

    JwtFilter(JwtService j, UserDetailsLoader l) {
        jwt = j;
        loader = l;
    }

    protected void doFilterInternal(
            HttpServletRequest r,
            HttpServletResponse s,
            FilterChain c
    ) throws ServletException, IOException {

        String h = r.getHeader("Authorization");

        if (h != null && h.startsWith("Bearer ")
                && SecurityContextHolder.getContext().getAuthentication() == null) {
            try {
                var d = loader.loadUserByUsername(jwt.read(h.substring(7)));
                var a = new UsernamePasswordAuthenticationToken(
                        d, null, d.getAuthorities()
                );
                SecurityContextHolder.getContext().setAuthentication(a);
            } catch (Exception ignored) {
                SecurityContextHolder.clearContext();
            }
        }

        c.doFilter(r, s);
    }
}

@Configuration
class SecurityConfig {

    @Bean
    SecurityFilterChain chain(HttpSecurity h, JwtFilter f) throws Exception {
        return h
                .csrf(c -> c.disable())
                .cors(c -> {})
                .sessionManagement(s ->
                        s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(a -> a
                        .requestMatchers(
                                "/auth/**",
                                "/paths/**",
                                "/lessons/**",
                                "/quizzes/**",
                                "/discussions"
                        ).permitAll()
                        .anyRequest().authenticated())
                .addFilterBefore(f, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    @Bean
    PasswordEncoder encoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    AuthenticationManager manager(AuthenticationConfiguration c) throws Exception {
        return c.getAuthenticationManager();
    }

    @Bean
    CorsConfigurationSource cors() {
        var c = new CorsConfiguration();

        c.setAllowedOrigins(List.of("http://localhost:5173"));
        c.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        c.setAllowedHeaders(List.of("*"));

        var s = new UrlBasedCorsConfigurationSource();
        s.registerCorsConfiguration("/**", c);

        return s;
    }
}

