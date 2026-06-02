package springboot.ex04.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryUserRepository implements UserRepository {

    private final Map<String, AppUser> users;

    public InMemoryUserRepository(PasswordEncoder passwordEncoder) {
        this.users = new ConcurrentHashMap<>();
        seedUsers(passwordEncoder);
    }

    private void seedUsers(PasswordEncoder passwordEncoder) {
        users.put("explorer_user", new AppUser(
            "explorer_user",
            passwordEncoder.encode("user123"),
            Set.of(Role.USER)
        ));

        users.put("explorer_admin", new AppUser(
            "explorer_admin",
            passwordEncoder.encode("admin123"),
            Set.of(Role.USER, Role.ADMIN)
        ));
    }

    @Override
    public Optional<AppUser> findByUsername(String username) {
        return Optional.ofNullable(users.get(username));
    }
}

