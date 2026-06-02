package springboot.ex04.auth.jwt;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import springboot.ex04.auth.common.dto.AuthRequest;
import springboot.ex04.auth.common.dto.AuthResponse;

import java.util.Map;

@RestController
@RequestMapping("/api/jwt")
public class JwtAuthController {

    private final JwtAuthService jwtAuthService;

    public JwtAuthController(JwtAuthService jwtAuthService) {
        this.jwtAuthService = jwtAuthService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest request) {
        return ResponseEntity.ok(jwtAuthService.login(request));
    }

    @GetMapping("/me")
    public Map<String, Object> me(Authentication authentication) {
        return Map.of(
            "authenticationType", "JWT",
            "username", authentication.getName(),
            "authorities", authentication.getAuthorities()
        );
    }
}

