package org.example.studentassignment.config;

import org.example.studentassignment.security.JwtAuthenticationEntryPoint;
import org.example.studentassignment.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtFilter;
    private final JwtAuthenticationEntryPoint entryPoint;

    public SecurityConfig(
            JwtAuthenticationFilter jwtFilter,
            JwtAuthenticationEntryPoint entryPoint
    ) {
        this.jwtFilter = jwtFilter;
        this.entryPoint = entryPoint;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .cors(cors -> {})
                .csrf(csrf -> csrf.disable())
                .httpBasic(httpBasic -> httpBasic.disable())
                .formLogin(form -> form.disable())

                .exceptionHandling(e -> e.authenticationEntryPoint(entryPoint))

                .sessionManagement(s ->
                        s.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .authorizeHttpRequests(auth -> auth

                        // ===== PUBLIC =====
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers("/auth/**").permitAll()
                        .requestMatchers("/file/assignment-pdf/**").permitAll()
                        // 🔓 allow pdf download
                        .requestMatchers("/file/assignment-pdf/**").permitAll()

                        .requestMatchers(HttpMethod.DELETE, "/assignment/**").hasAuthority("ROLE_TEACHER")

                        // ===== STUDENT =====
                        .requestMatchers("/assignment/student").hasAuthority("ROLE_STUDENT")
                        .requestMatchers("/submission/submit").hasAuthority("ROLE_STUDENT")
                        .requestMatchers("/submission/marks/**").hasAuthority("ROLE_STUDENT")
                        .requestMatchers("/profile/**").authenticated()

                        // ===== TEACHER =====
                        .requestMatchers("/assignment/create").hasAuthority("ROLE_TEACHER")
                        .requestMatchers("/assignment/create-with-pdf").hasAuthority("ROLE_TEACHER")
                        .requestMatchers("/assignment/teacher").hasAuthority("ROLE_TEACHER")
                        .requestMatchers("/assignment/unlock-code/**").hasAuthority("ROLE_TEACHER")

                        .requestMatchers("/submission/assignment/**").hasAuthority("ROLE_TEACHER")
                        .requestMatchers("/evaluation/**").hasAuthority("ROLE_TEACHER")
                        .requestMatchers("/submission/download/**").hasAuthority("ROLE_TEACHER")

                        .anyRequest().authenticated()
                )

                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}