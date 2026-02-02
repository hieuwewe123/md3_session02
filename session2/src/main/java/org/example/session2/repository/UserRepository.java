package org.example.session2.repository;

import org.example.session2.entity.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {

    private final List<User> users = new ArrayList<>();

    public UserRepository() {
        users.add(new User(1L, "admin", "admin@example.com", "ADMIN"));
        users.add(new User(2L, "nguyenvanA", "a@example.com", "MEMBER"));
        users.add(new User(3L, "tranvanB", "b@example.com", "MEMBER"));
    }

    public List<User> findAll() {
        return new ArrayList<>(users);
    }

    public Optional<User> findById(Long id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }
}