package com.blogplatform.service;

import com.blogplatform.dto.LoginRequest;
import com.blogplatform.dto.SignupRequest;
import com.blogplatform.dto.UserDTO;
import com.blogplatform.entity.User;
import com.blogplatform.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User signup(SignupRequest request) throws Exception {
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new Exception("Passwords do not match");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new Exception("Email already registered");
        }

        User user = new User(request.getEmail(), request.getName(), request.getPassword(), "USER");
        return userRepository.save(user);
    }

    public User login(LoginRequest request) throws Exception {
        Optional<User> userOptional = userRepository.findByEmail(request.getEmail());

        if (userOptional.isEmpty()) {
            throw new Exception("User not found");
        }

        User user = userOptional.get();
        if (!user.getPassword().equals(request.getPassword())) {
            throw new Exception("Invalid password");
        }

        return user;
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public UserDTO convertToDTO(User user) {
        return new UserDTO(user.getId(), user.getEmail(), user.getName(), user.getRole());
    }
}
