package com.sibkm.clientapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/dashboardPeserta")
    public String dashboardPeserta() {
        return "peserta/dashboardPeserta"; // Menampilkan halaman login, bukan redirect
    }

    @GetMapping("/dashboardMentor")
    public String dashboardMentor() {
        return "mentor/dashboardMentor"; // Menampilkan halaman login, bukan redirect
    }

}
