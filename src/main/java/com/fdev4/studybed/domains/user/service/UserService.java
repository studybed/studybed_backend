package com.fdev4.studybed.domains.user.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.fdev4.studybed.domains.user.User;
import com.fdev4.studybed.domains.user.dto.SignupDtoIn;
import com.fdev4.studybed.domains.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public String signup(SignupDtoIn input) {
        if (userRepository.findByEmail(input.email()) != null) {
            return "USER_ALREADY_EXIST";
        }
        User user = User.from(input);
        userRepository.save(user);
        user = user.setCreatedBy();
        userRepository.save(user);

        return "SUCCESS";
    }

    // CRUD 예시
    // Update
    public User updateUser(User user) {
        return userRepository.save(user);
    }

    // Read
    public Optional<User> getUser(UUID id) {
        return userRepository.findById(id);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Delete
    public void deleteUser(UUID id) {
        userRepository.deleteById(id);
    }
}
