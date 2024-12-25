package com.sibkm.clientapp.controller;

import com.sibkm.clientapp.service.DetailUserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@AllArgsConstructor
// @RequestMapping("/api/detail-users")
public class KelolaPesertaController {
    private DetailUserService detailUserService;

    @GetMapping("/view-peserta")
    public String getAll(Model model) {
        model.addAttribute("detail", detailUserService.getAll());
        return "mentor/dataPeserta";
    }
}
