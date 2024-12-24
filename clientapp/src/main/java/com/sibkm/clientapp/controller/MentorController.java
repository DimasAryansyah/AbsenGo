package com.sibkm.clientapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.sibkm.clientapp.service.DetailAbsensiService;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
@RequestMapping("/rekap-peserta")
public class MentorController {
    private DetailAbsensiService absensiService;

    // menu melihat rekap peserta
    @GetMapping
    public String getAll(Model model) {
        model.addAttribute("rekapList", absensiService.getAll());
        return "mentor/dataRekapPeserta"; // Ganti dengan nama template Anda
    }
    // menu melihat info peserta
    // @GetMapping("/info-peserta")
    // public String infoPeserta() {
    // return "mentor/dataPeserta";
    // }

    // menu mengelola agenda
    // @GetMapping("/kelola-agenda")
    // public String kelolaAgenda() {
    // return "mentor/dataAgenda";
    // }

}
