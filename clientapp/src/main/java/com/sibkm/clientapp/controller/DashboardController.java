package com.sibkm.clientapp.controller;

import java.security.Principal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.sibkm.clientapp.helper.SessionManager;
import com.sibkm.clientapp.entity.DetailAbsensi;
import com.sibkm.clientapp.service.DetailAbsensiService;

@Controller
public class DashboardController {
    @Autowired
    private DetailAbsensiService detailAbsensiService;

    // @Autowired
    // private SessionManager sessionManager; // Deklarasikan SessionManager

    // // @GetMapping("/dashboard-peserta")
    // // public String dashboardPeserta(Model model, @RequestParam Long idUser) {
    // // // Ambil data DetailAbsensi berdasarkan id_user
    // // List<DetailAbsensi> detailAbsensiList =
    // // detailAbsensiService.getAllByUserId(idUser);
    // // model.addAttribute("detailAbsensiList", detailAbsensiList);
    // // return "peserta/dashboardPeserta"; // Ganti dengan nama template Anda
    // // }

    @GetMapping("/dashboard-peserta")
    public String dashboardPeserta(Model model, Principal principal) {
        // Ambil username dari Principal
        String username = principal.getName();

        // Tambahkan username ke model
        model.addAttribute("username", username);
        return "peserta/dashboardPeserta";
    }

    @GetMapping("/dashboard-mentor")
    public String dashboardPeserta(Model model) {
        model.addAttribute("rekapList", detailAbsensiService.getAll());
        return "mentor/dashboardMentor"; // Kembalikan view
    }

    @GetMapping("/rekap-peserta")
    public String rekapPeserta(Model model) {
        model.addAttribute("rekapList", detailAbsensiService.getAll());
        return "mentor/dataRekapPeserta"; // Kembalikan view
    }

}
