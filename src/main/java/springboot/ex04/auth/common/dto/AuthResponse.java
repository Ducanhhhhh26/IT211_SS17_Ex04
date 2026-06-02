package springboot.ex04.auth.common.dto;

public record AuthResponse(
    String type,
    String credential,
    Long expiresInSeconds,
    String username,
    String message
) {
}

