package springboot.ex04.auth.jwt;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import springboot.ex04.auth.common.dto.AuthRequest;
import springboot.ex04.auth.common.dto.AuthResponse;

@Service
public class JwtAuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;

    public JwtAuthService(AuthenticationManager authenticationManager, JwtTokenProvider jwtTokenProvider) {
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    public AuthResponse login(AuthRequest request) {
        Authentication authentication = authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken.unauthenticated(request.username(), request.password())
        );

        String token = jwtTokenProvider.createToken(authentication.getName());

        return new AuthResponse(
            "BEARER",
            token,
            jwtTokenProvider.getExpirationSeconds(),
            authentication.getName(),
            "Login successful. Use Authorization: Bearer <token> header."
        );
    }
}

