package com.ex.config.security.filters;

import com.ex.config.security.authenticationtoken.CustomAuthenticationToken;
import com.ex.config.security.manager.CustomAuthenticationManager;
import lombok.AllArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

//2
@Component
@AllArgsConstructor
public class CustomAuthenticationFilter extends OncePerRequestFilter {
    // 1. Create an Authentication object that is not authenticated yet
// 2. Delegate the Authentication object to the AuthenticationManager
// 3. Receive the authenticated object back from the manager
// 4. If authentication succeeds, continue to the next filter in the chain
    private final CustomAuthenticationManager customAuthenticationManager;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String key = String.valueOf(request.getHeader("key")); // header name can be anything, but must match Postman, Get the value coming from the header named key.
        CustomAuthenticationToken customAuthenticationToken = new CustomAuthenticationToken(false, key); //not authenticated yet
        var a = customAuthenticationManager.authenticate(customAuthenticationToken);
        if (a.isAuthenticated()) {
            SecurityContextHolder.getContext().setAuthentication(a);
        }

        filterChain.doFilter(request, response);
    }
}
/*Read the API key from the request.
Put it inside an Authentication object.
Send it to the AuthenticationManager.*/