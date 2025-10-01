package br.com.susfast.api.infra.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtService jwtService;

    public SecurityConfig(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable());
        http.sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        http.addFilterBefore(new JwtAuthenticationFilter(jwtService), UsernamePasswordAuthenticationFilter.class);

        http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/**", "/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()
                .requestMatchers("/queue/**").hasAnyRole("PROFESSIONAL","ADMIN")
                .requestMatchers("/records/**").hasAnyRole("PROFESSIONAL","ADMIN","PATIENT")
                .requestMatchers("/schedules/**").hasAnyRole("PROFESSIONAL","ADMIN","PATIENT")
                .requestMatchers("/triage/**").hasAnyRole("PROFESSIONAL","ADMIN","PATIENT")
                .requestMatchers("/appointments/**").hasAnyRole("PROFESSIONAL","ADMIN","PATIENT")
                .anyRequest().authenticated()
        );
        return http.build();
    }
}
