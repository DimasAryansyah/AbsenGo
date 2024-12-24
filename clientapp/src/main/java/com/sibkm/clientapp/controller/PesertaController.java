package com.sibkm.clientapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;

import com.sibkm.clientapp.service.AgendaService;
//import com.sibkm.clientapp.service.DetailUserService;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class PesertaController {
    // private DetailUserService detailUserService;
    private AgendaService agendaService;

    // menu profil peserta
    @GetMapping("/profil")
    public String viewProfil() {
        return "peserta/profil";
    }

    // menu profil peserta
    // @GetMapping("/agenda")
    // public String viewAgenda() {
    // return "peserta/agenda";
    // }

    // Menampilkan semua data agenda untuk peserta
    @GetMapping("/list-agenda")
    public String getAllAgenda(Model model) {
        model.addAttribute("agendaList", agendaService.getAll());
        return "peserta/agenda"; // Ganti dengan nama template Anda
    }
}
