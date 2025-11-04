# TODO: Remove JWT and Switch to Session-Based Authentication

## Backend Changes
- [x] Delete JWT files: JwtService.java, JwtUtil.java, JwtAuthenticationFilter.java
- [x] Update SecurityConfig.java: Remove JWT filter injection and usage, change sessionCreationPolicy to ALWAYS
- [x] Update AuthService.java: Remove JwtService dependency and token generation in login method
- [x] Update AuthResponse.java: Remove token field
- [x] Update application.properties: Remove jwt.secret and jwt.expiration

## Frontend Changes
- [x] Update auth.service.ts: Remove token-related methods, update saveAuthData to not save token, adjust isLoggedIn to check role/username in localStorage
- [x] Update auth-interceptor.ts: Remove Authorization header since sessions handle authentication
- [x] Update login.ts: Remove token from saveAuthData call
- [x] Update register.ts: Remove token check in response handling

## Followup
- [x] Test login and register functionality
- [x] Verify session management works correctly
