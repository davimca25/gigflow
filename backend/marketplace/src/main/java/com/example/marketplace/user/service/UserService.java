package com.example.marketplace.user.service;

import com.example.marketplace.user.domain.Role;
import com.example.marketplace.user.domain.User;
import com.example.marketplace.user.dto.CreateUserRequest;
import com.example.marketplace.user.dto.UserResponse;
import com.example.marketplace.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse create(CreateUserRequest createUserRequest) {
        String email = createUserRequest.email().trim().toLowerCase();

        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email already in use");
        }

        User user = new User();
        user.setName(createUserRequest.name());
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(createUserRequest.password()));
        user.getRoles().add(Role.CLIENT);
        user.setActive(true);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        User savedUser = userRepository.save(user);

        return UserResponse.from(savedUser);
    }

    @Transactional(readOnly = true)
    public UserResponse findById(UUID id) {
        User userFound = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found " + id));

        return UserResponse.from(userFound);
    }

    public List<UserResponse> findAll() {

    }

    public void updateName() {

    }

    public void deactivate() {

    }
}
