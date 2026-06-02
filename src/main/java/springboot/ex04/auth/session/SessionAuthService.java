package springboot.ex04.auth.session;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Service;
import springboot.ex04.auth.common.dto.AuthRequest;
import springboot.ex04.auth.common.dto.AuthResponse;

@Service
public class SessionAuthService {

    private final AuthenticationManager authenticationManager;

    public SessionAuthService(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    public AuthResponse login(AuthRequest request, HttpServletRequest httpServletRequest) {
        Authentication authentication = authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken.unauthenticated(request.username(), request.password())
        );

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);
        SecurityContextHolder.setContext(context);

        httpServletRequest.getSession(true)
            .setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, context);

        return new AuthResponse(
            "SESSION",
            httpServletRequest.getSession(false).getId(),
            null,
            authentication.getName(),
            "Login successful. Use JSESSIONID cookie for subsequent requests."
        );
    }

    public AuthResponse logout(HttpServletRequest httpServletRequest) {
        if (httpServletRequest.getSession(false) != null) {
            httpServletRequest.getSession(false).invalidate();
        }
        SecurityContextHolder.clearContext();

        return new AuthResponse("SESSION", null, null, null, "Logged out successfully");
    }
}

