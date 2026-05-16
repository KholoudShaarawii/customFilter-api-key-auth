package com.ex.config.security.manager;

import com.ex.config.security.provider.CustomAuthenticationProvider;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Component
public class CustomAuthenticationManager implements AuthenticationManager { //It took the Authentication token and sent it to the Provider.

    private CustomAuthenticationProvider provider;

    //the real object inside it is CustomAuthentication.
    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        if (provider.supports(authentication.getClass())) { // authentication.getClass() -> CustomAuthentication.class

            return provider.authenticate(authentication);
        }
        throw new BadCredentialsException(" BadCredential");

    }
}
