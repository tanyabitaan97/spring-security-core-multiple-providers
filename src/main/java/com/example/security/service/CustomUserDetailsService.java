package com.example.security.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final Map<String, UserDetails> users = Map.of(
            "alice", User.withUsername("alice").password("$2a$10$8N3k2g5uXx1tS5Z0YyXnSOpYwz4w7oY5q0rOQ9Xo7jW1E0Wk1o7XO").roles("USER").build(),
            "admin", User.withUsername("admin").password("$2a$10$8N3k2g5uXx1tS5Z0YyXnSOpYwz4w7oY5q0rOQ9Xo7jW1E0Wk1o7XO").roles("ADMIN").build()
    );

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if (!users.containsKey(username)) {
            throw new UsernameNotFoundException("User not found: " + username);
        }
        return users.get(username);
    }
}
