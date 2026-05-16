package com.ex.config.security.provider;

import com.ex.config.security.authenticationtoken.CustomAuthenticationToken;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;


@Component
public class CustomAuthenticationProvider implements AuthenticationProvider {
    //the class that decides whether the key is valid or invalid.
    @Value("${secret.key}")
    private String key;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        CustomAuthenticationToken customAuthenticationToken = (CustomAuthenticationToken) authentication;

        String headerKey = customAuthenticationToken.getKey();
        if (key.equals(headerKey)) {
            return new CustomAuthenticationToken(true, headerKey);
        }


        throw new BadCredentialsException(" BadCredential");

    }

    @Override
    public boolean supports(Class<?> authentication) {
        return CustomAuthenticationToken.class.equals(authentication);
    }
}
