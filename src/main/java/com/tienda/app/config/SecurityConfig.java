package com.tienda.app.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.tienda.app.filter.JwtAuthFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthFilter jwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        return http
                .csrf(csrf -> csrf.disable())

                // ✅ CORS habilitado
                .cors(Customizer.withDefaults())

                // ✅ Stateless JWT
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth

    // PREFLIGHT
    .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

    // AUTH
    .requestMatchers("/api/auth/**").permitAll()

    // PRODUCTS
    .requestMatchers("/api/products/**").permitAll()

    // COUPONS ✅
    .requestMatchers(HttpMethod.GET, "/api/coupons/**").permitAll()

    // USER
    .requestMatchers(HttpMethod.POST, "/api/orders/create").authenticated()
    .requestMatchers(HttpMethod.GET, "/api/orders/{id}").authenticated()
    .requestMatchers("/api/orders/**").authenticated()
    .requestMatchers("/api/users/me/**").authenticated()


    // ADMIN
    .requestMatchers(HttpMethod.GET, "/api/orders/**").hasRole("ADMIN")
    .requestMatchers(HttpMethod.PUT, "/api/orders/**").hasRole("ADMIN")

)


                // 🛑 VER PEDIDOS SOLO ADMIN

                // ✅ JWT Filter
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)

                .build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
