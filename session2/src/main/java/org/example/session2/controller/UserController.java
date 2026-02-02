package org.example.session2.controller;
import org.example.session2.entity.User;
import org.example.session2.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(
            @RequestParam(required = false) String search) {

        List<User> users = userService.findAllUsers();

        if (search != null && !search.trim().isEmpty()) {
            String searchLower = search.trim().toLowerCase();

            users = users.stream()
                    .filter(user ->
                            user.getUsername().toLowerCase().contains(searchLower) ||
                                    user.getEmail().toLowerCase().contains(searchLower) ||
                                    (user.getUsername() != null && user.getUsername().toLowerCase().contains(searchLower))
                    )
                    .collect(Collectors.toList());
        }

        return ResponseEntity.ok(users);
    }
}