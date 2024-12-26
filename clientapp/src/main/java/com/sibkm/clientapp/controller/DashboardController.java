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
import com.sibkm.clientapp.service.GetIdUserService;

@Controller
public class DashboardController {
    @Autowired
    private DetailAbsensiService detailAbsensiService;

    @Autowired
    private GetIdUserService getIdUserService;

    @GetMapping("/dashboard-peserta")
    public String dashboardPeserta(Model model, Principal principal) {
        // Ambil username dari Principal
        String username = principal.getName();

        // Ambil id_user dari service
        Long idUser = getIdUserService.getIdByUsername(username);

        // Kirimkan data ke view
        model.addAttribute("username", username);
        model.addAttribute("id_user", idUser);
        return "peserta/dashboardPeserta";
    }

    @GetMapping("/dashboard-mentor")
    public String dashboardPeserta(Model model) {
        // Ambil rekap data absensi tanpa memerlukan username atau autentikasi
        model.addAttribute("rekapList", detailAbsensiService.getAll());

        return "mentor/dashboardMentor"; // Kembalikan view
    }

    @GetMapping("/rekap-peserta")
    public String rekapPeserta(Model model) {
        model.addAttribute("rekapList", detailAbsensiService.getAll());
        return "mentor/dataRekapPeserta"; // Kembalikan view
    }

}
