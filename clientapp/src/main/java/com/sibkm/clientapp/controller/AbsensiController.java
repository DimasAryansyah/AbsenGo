package com.sibkm.clientapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

import com.sibkm.clientapp.entity.Absensi;
import com.sibkm.clientapp.entity.DetailAbsensi;
import com.sibkm.clientapp.service.AbsensiService;
import com.sibkm.clientapp.service.DetailAbsensiService;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
@RequestMapping("/dashboard-peserta")
public class AbsensiController {
    @Autowired
    private AbsensiService absensiService;

    @Autowired
    private DetailAbsensiService detailAbsensiService;

    @PostMapping("/absen")
    public String createAbsensiAndDetailAbsensi(DetailAbsensi detailAbsensi, String tanggal, Long id_user) {

        // Create Absensi
        Absensi absensi = new Absensi();
        absensi.setTanggal(tanggal); // Set the date from the form
        Absensi createdAbsensi = absensiService.create(absensi); // Create Absensi

        // Create DetailAbsensi
        detailAbsensi.setAbsensi(createdAbsensi); // Link DetailAbsensi to Absensi
        detailAbsensiService.create(detailAbsensi, id_user); // Pass id_user to the service method

        return "redirect:/dashboard-peserta"; // Redirect to the dashboard or any other page
    }

}
