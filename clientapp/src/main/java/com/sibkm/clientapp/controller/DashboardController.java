package com.sibkm.clientapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/dashboard-peserta")
    public String dashboardPeserta() {
        return "peserta/dashboardPeserta";
    }

    // @GetMapping("/dashboard-mentor")
    // public String dashboardMentor() {
    // return "mentor/dashboardMentor";
    // }

}
