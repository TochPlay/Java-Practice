package com.example.supplychain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.supplychain.entity.User;
import com.example.supplychain.exception.ResourceNotFoundException;
import com.example.supplychain.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

   public User getUserById(Long id) {

    return userRepository.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "User not found with id: " + id
                    ));
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public User updateUser(Long id, User updatedUser) {

    User user = getUserById(id);

    user.setEmail(updatedUser.getEmail());
    user.setPassword(updatedUser.getPassword());
    user.setRole(updatedUser.getRole());

    return userRepository.save(user);
}
}