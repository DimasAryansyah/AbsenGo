package com.sibkm.clientapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

import com.sibkm.clientapp.service.AbsensiService;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class AbsensiController {
    private AbsensiService absensiService;

    // Get All Active Peserta
    // @GetMapping("/dashboard-mentor")
    // public String getAll(Model model) {
    // model.addAttribute("absensi", absensiService.getAll());
    // return "mentor/dashboardMentor";
    // }

    @GetMapping("/dashboard-mentor")
    public String dashboardM() {
        return "mentor/dashboardMentor";
    }
}
