# Spring Security API Key Authentication

 project to understand custom authentication in Spring Security.

## Idea

The client sends an API key in the request header:

```text
key: secret

Spring Security checks this key before allowing access to the controller.

Flow
Request
↓
CustomAuthenticationFilter
↓
Read API key
↓
Create CustomAuthenticationToken
↓
Send token to AuthenticationManager
↓
AuthenticationProvider validates the key
↓
Store authentication in SecurityContext
↓
Controller
Main Classes
SecurityConfig: adds the custom filter to Spring Security.
CustomAuthenticationFilter: reads the API key from the request.
CustomAuthenticationToken: holds the API key and authentication state.
CustomAuthenticationManager: sends the token to the provider.
CustomAuthenticationProvider: validates the API key.
Example

application.properties

secret.key=secret

Request header:

key: secret
