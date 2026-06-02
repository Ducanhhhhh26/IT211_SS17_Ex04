package springboot.ex04.user;

import java.util.Optional;

public interface UserRepository {
    Optional<AppUser> findByUsername(String username);
}

