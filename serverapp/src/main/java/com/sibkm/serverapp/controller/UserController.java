package com.sibkm.serverapp.controller;

import com.sibkm.serverapp.DTO.UserDTO;
import com.sibkm.serverapp.entity.Role;
import com.sibkm.serverapp.entity.User;
import com.sibkm.serverapp.repository.RoleRepository;
import com.sibkm.serverapp.repository.UserRepository;
import com.sibkm.serverapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;
    private final UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // With-DTO
    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(user -> new UserDTO(
                        user.getId_user(),
                        user.getUsername(),
                        user.getPassword(),
                        user.getEmail(),
                        user.getRole().getId_role()))
                .collect(Collectors.toList());
    }

    // With-DTO
    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long id) {
        return userService.getUserById(id) // Ambil User dari service
                .map(user -> {
                    // Mapping dari User ke UserDTO
                    UserDTO userDTO = new UserDTO(
                            user.getId_user(),
                            user.getUsername(),
                            user.getPassword(),
                            user.getEmail(),
                            user.getRole().getId_role() // Ambil ID role
                    );
                    return ResponseEntity.ok(userDTO); // Kembalikan sebagai ResponseEntity
                })
                .orElse(ResponseEntity.notFound().build()); // Jika tidak ditemukan
    }

    // With-DTO
    @PostMapping
    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO userDTO) {
        if (userDTO.getIdrole() == null) {
            throw new RuntimeException("Role ID cannot be null");
        }

        // Mapping DTO ke Entity
        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setEmail(userDTO.getEmail());

        // Pastikan Role berdasarkan ID ditemukan
        Role role = roleRepository.findById(userDTO.getIdrole())
                .orElseThrow(() -> new RuntimeException("Role not found"));
        user.setRole(role);

        // Cek apakah password ada dan valid
        if (userDTO.getPassword() == null || userDTO.getPassword().isEmpty()) {
            throw new RuntimeException("Password cannot be null or empty");
        }

        // Menyimpan password sebagai plain text
        user.setPassword(userDTO.getPassword());

        // Simpan user
        User savedUser = userService.saveUser(user);

        // Mapping kembali ke DTO
        UserDTO savedUserDTO = new UserDTO(savedUser.getId_user(), savedUser.getUsername(), savedUser.getPassword(),
                savedUser.getEmail(), savedUser.getRole().getId_role());

        return ResponseEntity.ok(savedUserDTO);
    }

    // With-DTO
    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Long id, @RequestBody UserDTO userDTO) {
        try {
            // Cari user berdasarkan ID
            User existingUser = userService.getUserById(id)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            // Update fields user dengan data yang baru
            existingUser.setUsername(userDTO.getUsername());
            existingUser.setEmail(userDTO.getEmail());

            // Jika password diberikan dalam DTO, update password
            if (userDTO.getPassword() != null && !userDTO.getPassword().isEmpty()) {
                existingUser.setPassword(userDTO.getPassword()); // Simpan password sebagai plain text
            }

            // Update role berdasarkan ID role
            if (userDTO.getIdrole() != null) {
                Role role = roleRepository.findById(userDTO.getIdrole())
                        .orElseThrow(() -> new RuntimeException("Role not found"));
                existingUser.setRole(role);
            }

            // Simpan perubahan user
            User updatedUser = userService.saveUser(existingUser);

            // Mapping kembali ke DTO
            UserDTO updatedUserDTO = new UserDTO(
                    updatedUser.getId_user(),
                    updatedUser.getUsername(),
                    updatedUser.getPassword(), // Mengambil password (plain text)
                    updatedUser.getEmail(),
                    updatedUser.getRole().getId_role());

            return ResponseEntity.ok(updatedUserDTO);
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    // With-DTO
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        try {
            // Cek apakah user dengan ID ada
            userService.getUserById(id).orElseThrow(() -> new RuntimeException("User not found"));

            // Hapus user
            userService.deleteUser(id);

            return ResponseEntity.noContent().build(); // Mengembalikan status 204 No Content
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build(); // Mengembalikan status 404 Not Found jika user tidak ditemukan
        }
    }
}
