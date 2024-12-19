package com.sibkm.serverapp.service;

import com.sibkm.serverapp.entity.Bidang;
import com.sibkm.serverapp.entity.DetailMbkm;
import com.sibkm.serverapp.entity.DetailUser;
import com.sibkm.serverapp.entity.Role;
import com.sibkm.serverapp.entity.User;
import com.sibkm.serverapp.model.request.LoginRequest;
import com.sibkm.serverapp.model.request.RegistrationRequest;
import com.sibkm.serverapp.model.response.LoginResponse;
import com.sibkm.serverapp.repository.BidangRepository;
import com.sibkm.serverapp.repository.DetailMbkmRepository;
import com.sibkm.serverapp.repository.DetailUserRepository;
import com.sibkm.serverapp.repository.UserRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.stream.Collectors;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolderStrategy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final DetailUserRepository detailUserRepository;
    private final DetailMbkmRepository detailMbkmRepository;
    private final BidangRepository bidangRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authManager;
    private final AppUserDetailService appUserDetailService;
    private final SecurityContextHolderStrategy securityContextHolderStrategy;
    private final SecurityContextRepository securityContextRepository;
    private final RoleService roleService;

    // Registrasi pengguna
    public User registration(RegistrationRequest registrationRequest) {
        // Membuat entitas User dan properti terkait
        User user = new User();
        DetailUser detailUser = new DetailUser();
        DetailMbkm detailMbkm = new DetailMbkm();
        Bidang bidang = new Bidang();

        // Menyalin data dari request ke entitas yang relevan
        BeanUtils.copyProperties(registrationRequest, user);
        BeanUtils.copyProperties(registrationRequest, detailUser);
        BeanUtils.copyProperties(registrationRequest, detailMbkm);
        BeanUtils.copyProperties(registrationRequest, bidang);

        // Enkripsi password
        user.setPassword(passwordEncoder.encode(registrationRequest.getPassword()));

        // Menyimpan entitas DetailUser, DetailMbkm, dan Bidang
        detailUserRepository.save(detailUser);
        detailMbkmRepository.save(detailMbkm);
        bidangRepository.save(bidang);

        // Menambahkan Role default (misalnya Role User)
        Role role = roleService.getById(1L); // Mengambil Role dengan ID 1
        user.setRole(role);

        // Menghubungkan DetailUser, DetailMbkm, Bidang dengan User
        user.setDetailUser(detailUser);
        user.setDetailMbkm(detailMbkm);
        user.setBidang(bidang);

        // Menyimpan User
        return userRepository.save(user);
    }

    // Login pengguna
    public LoginResponse login(
            LoginRequest loginRequest,
            HttpServletRequest request,
            HttpServletResponse response) {
        // Membuat token autentikasi
        UsernamePasswordAuthenticationToken authReq = new UsernamePasswordAuthenticationToken(
                loginRequest.getUsername(),
                loginRequest.getPassword());

        // Melakukan autentikasi
        Authentication auth = authManager.authenticate(authReq);

        // Menyimpan SecurityContext
        SecurityContext context = securityContextHolderStrategy.createEmptyContext();
        context.setAuthentication(auth);
        securityContextHolderStrategy.setContext(context);
        securityContextRepository.saveContext(context, request, response);

        // Mengambil detail pengguna
        UserDetails userDetails = appUserDetailService.loadUserByUsername(loginRequest.getUsername());

        // Mengambil data User dari database
        User user = userRepository
                .findByUsernameOrEmail(loginRequest.getUsername(), loginRequest.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Mengambil otoritas pengguna
        List<String> authorities = userDetails.getAuthorities().stream()
                .map(authority -> authority.getAuthority())
                .collect(Collectors.toList());

        // Membuat LoginResponse
        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setUsername(userDetails.getUsername());
        loginResponse.setEmail(user.getEmail());
        loginResponse.setAuthorities(authorities);

        return loginResponse;
    }

    public User addRole(Long userId, Role role) {
        // Cari user berdasarkan ID
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Tetapkan role
        user.setRole(role);

        // Simpan perubahan
        return userRepository.save(user);
    }

    // Memperbarui role pengguna
    public User updateRole(Long userId, Long roleId) {
        // Mencari User berdasarkan ID
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Mengambil Role baru
        Role role = roleService.getById(roleId);

        // Memperbarui role
        user.setRole(role);

        // Menyimpan perubahan
        return userRepository.save(user);
    }
}
