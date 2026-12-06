package com.example.marketplace.user.service;

import com.example.marketplace.user.domain.Role;
import com.example.marketplace.user.domain.User;
import com.example.marketplace.user.dto.CreateUserRequest;
import com.example.marketplace.user.dto.UpdateUserRequest;
import com.example.marketplace.user.dto.UserResponse;
import com.example.marketplace.user.exception.EmailAlreadyInUseException;
import com.example.marketplace.user.exception.UserNotFoundException;
import com.example.marketplace.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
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
            throw new EmailAlreadyInUseException("Email already in use");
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
                .orElseThrow(() -> new UserNotFoundException("User not found " + id));

        return UserResponse.from(userFound);
    }

    @Transactional(readOnly = true)
    public Page<UserResponse> findAll(Pageable pageable) {
        return userRepository.findAll(pageable).map(UserResponse::from);
    }

    @Transactional
    public UserResponse updateName(UUID id, UpdateUserRequest request) {
        User userFound = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found " + id));

        userFound.setName(request.name().trim());
        userFound.setUpdatedAt(LocalDateTime.now());

        return UserResponse.from(userFound);
    }

    @Transactional
    public void deactivate(UUID id) {
        User userFound = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found " + id));

        userFound.setActive(false);
        userFound.setUpdatedAt(LocalDateTime.now());
    }
}
