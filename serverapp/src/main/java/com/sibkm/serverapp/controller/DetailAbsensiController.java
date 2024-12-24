package com.sibkm.serverapp.controller;

import com.sibkm.serverapp.entity.DetailAbsensi;
import com.sibkm.serverapp.service.DetailAbsensiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detail-absensi")
public class DetailAbsensiController {
    @Autowired
    private DetailAbsensiService detailAbsensiService;

    @GetMapping
    public List<DetailAbsensi> getAllDetailAbsensi() {
        return detailAbsensiService.getAllDetailAbsensi();
    }

    // Endpoint untuk mendapatkan semua DetailAbsensi berdasarkan id_user
    // @GetMapping("/user/{id_user}")
    // public ResponseEntity<List<DetailAbsensi>> getAllByUserId(@PathVariable Long
    // id_user) {
    // List<DetailAbsensi> detailAbsensiList =
    // detailAbsensiService.getAllByUserId(id_user);
    // return ResponseEntity.ok(detailAbsensiList); // Mengembalikan ResponseEntity
    // dengan daftar DetailAbsensi
    // }

    @GetMapping("/{id}")
    public ResponseEntity<DetailAbsensi> getDetailAbsensiById(@PathVariable Long id) {
        return detailAbsensiService.getDetailAbsensiById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public DetailAbsensi createDetailAbsensi(@RequestBody DetailAbsensi detailAbsensi) {
        return detailAbsensiService.saveDetailAbsensi(detailAbsensi);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetailAbsensi> updateDetailAbsensi(@PathVariable Long id,
            @RequestBody DetailAbsensi detailAbsensiDetails) {
        try {
            DetailAbsensi updatedDetailAbsensi = detailAbsensiService.updateDetailAbsensi(id, detailAbsensiDetails);
            return ResponseEntity.ok(updatedDetailAbsensi);
        } catch (RuntimeException ex) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDetailAbsensi(@PathVariable Long id) {
        detailAbsensiService.deleteDetailAbsensi(id);
        return ResponseEntity.noContent().build();
    }
}
