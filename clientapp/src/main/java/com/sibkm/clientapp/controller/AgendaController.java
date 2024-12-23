package com.sibkm.clientapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import com.sibkm.clientapp.service.AgendaService;
//import com.sibkm.clientapp.entity.Agenda;
import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
// @RequestMapping("/api/agendas")
public class AgendaController {
    private AgendaService agendaService;

    // Get All Agenda
    @GetMapping("/kelola-agenda")
    public String getAll(Model model) {
        model.addAttribute("agenda", agendaService.getAll());
        return "mentor/dataAgenda";
    }

    // Create Agenda
    // @PostMapping
    // public String create(Agenda agenda) {
    // agendaService.create(agenda);
    // return "redirect:/kelola-agenda";
    // }
}
