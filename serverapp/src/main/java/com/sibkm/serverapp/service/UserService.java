package com.sibkm.serverapp.service;

import com.sibkm.serverapp.entity.Role;
import com.sibkm.serverapp.entity.User;
import com.sibkm.serverapp.repository.RoleRepository;
import com.sibkm.serverapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Transactional
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Transactional
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    // With-DTO
    @Transactional
    public User saveUser(User user) {
        // Pastikan Role yang dikaitkan dengan user sudah valid
        if (user.getRole() == null || user.getRole().getId_role() == null) {
            throw new RuntimeException("Role cannot be null");
        }

        // Verifikasi Role ID
        Role role = roleRepository.findById(user.getRole().getId_role())
                .orElseThrow(() -> new RuntimeException("Role not found"));
        user.setRole(role);


        // Simpan User ke dalam database
        return userRepository.save(user);
    }

    @Transactional
    public User updateUser(Long id, User userDetails) {
        return userRepository.findById(id).map(user -> {
            user.setUsername(userDetails.getUsername());
            user.setPassword(userDetails.getPassword());
            user.setEmail(userDetails.getEmail());
            return userRepository.save(user);
        }).orElseThrow(() -> new RuntimeException("User not found with id " + id));
    }

    @Transactional
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
