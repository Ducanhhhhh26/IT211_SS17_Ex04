package springboot.ex04.user;

import java.util.Set;

public record AppUser(String username, String passwordHash, Set<Role> roles) {
}

