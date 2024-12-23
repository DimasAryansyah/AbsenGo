package com.sibkm.clientapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PesertaController {

    // menu profil peserta
    @GetMapping("/profil")
    public String viewProfil() {
        return "peserta/profil";
    }

    // menu profil peserta
    @GetMapping("/agenda")
    public String viewAgenda() {
        return "peserta/agenda";
    }

}
