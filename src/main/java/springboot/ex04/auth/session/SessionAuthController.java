package springboot.ex04.auth.session;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import springboot.ex04.auth.common.dto.AuthRequest;
import springboot.ex04.auth.common.dto.AuthResponse;

@RestController
@RequestMapping("/api/session")
public class SessionAuthController {

    private final SessionAuthService sessionAuthService;

    public SessionAuthController(SessionAuthService sessionAuthService) {
        this.sessionAuthService = sessionAuthService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest request, HttpServletRequest httpServletRequest) {
        return ResponseEntity.ok(sessionAuthService.login(request, httpServletRequest));
    }

    @PostMapping("/logout")
    public ResponseEntity<AuthResponse> logout(HttpServletRequest httpServletRequest) {
        return ResponseEntity.ok(sessionAuthService.logout(httpServletRequest));
    }
}

