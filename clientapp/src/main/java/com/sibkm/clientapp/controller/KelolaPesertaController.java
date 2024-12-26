package com.sibkm.clientapp.controller;

import com.sibkm.clientapp.entity.DetailUser;
// import com.sibkm.clientapp.service.BidangService;
// import com.sibkm.clientapp.service.DetailMbkmService;
import com.sibkm.clientapp.service.DetailUserService;
import lombok.AllArgsConstructor;

//import java.util.List;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

@Controller
@AllArgsConstructor
@RequestMapping("/peserta")
public class KelolaPesertaController {
    private DetailUserService detailUserService;

    // Menampilkan semua data peserta
    @GetMapping
    public String getAll(Model model) {
        model.addAttribute("detail", detailUserService.getAll());
        return "mentor/dataPeserta";
    }

    // Menampilkan form edir data agenda
    @GetMapping("/edit/{id}")
    public String editPeserta(@PathVariable Long id, Model model) {
        model.addAttribute("detail", detailUserService.getByid(id));
        return "mentor/formEditAgenda";
    }

    // Mengedit data peserta
    @PutMapping("/edit/{id}")
    public String updatePeserta(@PathVariable Long id, @ModelAttribute DetailUser detailUser) {
        detailUserService.update(id, detailUser); // Mengupdate detailUser di database
        return "redirect:/peserta"; // Redirect ke halaman setelah update
    }
}
