package com.ex.config;

import com.ex.config.security.filters.CustomAuthenticationFilter;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

//1
@Configuration
@AllArgsConstructor
public class SecurityConfig { //SecurityConfig only adds the filter to the security chain

    private final CustomAuthenticationFilter customAuthenticationFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception { //the rules that Spring Security will apply to every request.
        return http.
                addFilterAt(customAuthenticationFilter, UsernamePasswordAuthenticationFilter.class) //Before the request enters the normal username/password filter, run my custom filter first.
                .authorizeRequests().anyRequest().authenticated()
                .and().build();
    }
}
