package com.sibkm.serverapp.model.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistrationRequest {

    private String username;
    private String password;
    private String email;

    // DetailUser attributes
    private String namaDepan;
    private String namaBelakang;

    // DetailMbkm attributes
    private String jenis;
    private String kampus;
    private String jurusan;

    // Bidang attributes
    private String namaBidang;
}
