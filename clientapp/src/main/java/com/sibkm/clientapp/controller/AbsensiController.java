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
    public String createAbsensiAndDetailAbsensi(DetailAbsensi detailAbsensi, String tanggal, Long userid) {
        // Set id_user pada detailAbsensi
        detailAbsensi.setId_user(userid); // Pastikan userId diisi dengan ID yang sesuai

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
    // @GetMapping("/dashboard-mentor")
    // public String dashboardMentor(Model model) {
    // List<DetailAbsensi> detailAbsensiList = detailAbsensiService.getAll(); //
    // Ambil semua data absensi
    // model.addAttribute("detailAbsensiList", detailAbsensiList);
    // return "mentor/dashboardMentor";
    // }

    // Menampilkan halaman dashboard peserta tanpa data
    // @GetMapping("/dashboard-peserta")
    // public String dashboarPeserta(Model model) {
    // // List<DetailAbsensi> absensipeserta = detailAbsensiService.getAll();
    // // model.addAttribute("detailAbsensiList", absensipeserta);
    // return "peserta/dashboard-peserta";
    // }

    // Menampilkan data berdasarkan id_user

    // @PostMapping("/absensi/create")
    // public String createAbsensiAndDetailAbsensi(DetailAbsensi detailAbsensi,
    // String tanggal) {
    // // Check if Absensi already exists for the given date
    // Absensi existingAbsensi = absensiService.getByDate(tanggal);
    // Long absensiId;

    // if (existingAbsensi != null) {
    // // If it exists, use the existing Absensi ID
    // absensiId = existingAbsensi.getId_absensi();
    // } else {
    // // If it does not exist, create a new Absensi
    // Absensi newAbsensi = new Absensi();
    // newAbsensi.setTanggal(tanggal); // Set the date for the new Absensi
    // Absensi createdAbsensi = absensiService.create(newAbsensi);
    // absensiId = createdAbsensi.getId_absensi();
    // }

    // // Set the Absensi ID in DetailAbsensi
    // Absensi absensi = new Absensi();
    // absensi.setId_absensi(absensiId); // Set the ID for DetailAbsensi
    // detailAbsensi.setAbsensi(absensi); // Set the Absensi object in DetailAbsensi
    // detailAbsensiService.create(detailAbsensi); // Create DetailAbsensi

    // return "redirect:/dashboard-peserta"; // Redirect to the dashboard or any
    // other page
    // }
}
