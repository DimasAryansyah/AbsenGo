package com.sibkm.clientapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;

import com.sibkm.clientapp.entity.Absensi;
import com.sibkm.clientapp.entity.DetailAbsensi;
import com.sibkm.clientapp.service.AbsensiService;
import com.sibkm.clientapp.service.DetailAbsensiService;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class AbsensiController {
    @Autowired
    private AbsensiService absensiService;

    @Autowired
    private DetailAbsensiService detailAbsensiService;

    @PostMapping("/create")
    public String createAbsensiAndDetailAbsensi(DetailAbsensi detailAbsensi, String tanggal) {
        // Create Absensi
        Absensi absensi = new Absensi();
        absensi.setTanggal(tanggal); // Set the date from the form
        Absensi createdAbsensi = absensiService.create(absensi); // Create Absensi

        // Create DetailAbsensi
        detailAbsensi.setAbsensi(createdAbsensi); // Link DetailAbsensi to Absensi
        detailAbsensiService.create(detailAbsensi); // Create DetailAbsensi

        return "redirect:/dashboard-peserta"; // Redirect to the dashboard or any other page
    }

    // Get All Active Peserta
    @GetMapping("/dashboard-mentor")
    public String dashboardMentor(Model model) {
        List<DetailAbsensi> detailAbsensiList = detailAbsensiService.getAll(); // Ambil semua data absensi
        model.addAttribute("detailAbsensiList", detailAbsensiList);
        return "mentor/dashboardMentor";
    }

    // @GetMapping("/dashboard-mentor")
    // public String dashboardM() {
    // return "mentor/dashboardMentor";
    // }
}
