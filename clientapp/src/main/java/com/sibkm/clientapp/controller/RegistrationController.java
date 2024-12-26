package com.sibkm.clientapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sibkm.clientapp.entity.User;
import com.sibkm.clientapp.model.request.RegistrationRequest;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@AllArgsConstructor
public class RegistrationController {

    @GetMapping("/registration")
    public String registrationForm(Model model) {
        model.addAttribute("registrationRequest", new RegistrationRequest());
        return "registration"; // Mengembalikan view untuk form registrasi
    }

    // @PostMapping("/registration")
    // public String register(RegistrationRequest registrationRequest) {
    // User newUser = registrationService.register(registrationRequest);
    // // Redirect ke halaman login atau dashboard setelah registrasi berhasil
    // return "redirect:/login"; // Atau ke halaman lain sesuai kebutuhan
    // }

}
