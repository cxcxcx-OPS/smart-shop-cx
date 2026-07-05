package com.smartshop.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/css/**", "/img/**", "/js/**").permitAll()
                .requestMatchers("/login", "/register", "/welcome", "/denied", "/info", "/info/**").permitAll()
                .requestMatchers("/shop", "/checkout", "/order/my", "/order/detail/**", "/order/create", "/order/confirmReceipt", "/order/return/**", "/order/returnRequest", "/review/add").authenticated()
                .requestMatchers("/user/manage", "/user/toggleActive", "/user/delete").hasRole("admin")
                .requestMatchers("/category/add", "/category/edit/**", "/category/delete/**").hasRole("admin")
                .requestMatchers("/product/add", "/product/edit/**", "/product/delete/**").hasRole("admin")
                .requestMatchers("/", "/index").hasRole("admin")
                .anyRequest().authenticated()
        );

        http.formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/doLogin")
                .successHandler(successHandler())
                .failureUrl("/login?error=true")
                .permitAll()
        );

        http.rememberMe(remember -> remember
                .key("smart-shop-remember-me-key-2026")
                .tokenValiditySeconds(604800)
        );

        http.logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout=true")
                .permitAll()
        );

        http.exceptionHandling(ex -> ex.accessDeniedPage("/denied"));
        http.csrf(csrf -> csrf.disable());
        http.headers(headers -> headers.frameOptions(frame -> frame.disable()));

        return http.build();
    }

    private AuthenticationSuccessHandler successHandler() {
        return (request, response, authentication) -> {
            var authorities = AuthorityUtils.authorityListToSet(authentication.getAuthorities());
            if (authorities.contains("ROLE_admin")) {
                response.sendRedirect("/");
            } else {
                response.sendRedirect("/shop");
            }
        };
    }
}
