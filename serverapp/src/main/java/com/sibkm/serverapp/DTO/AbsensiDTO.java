package com.sibkm.serverapp.DTO;

import lombok.Data;

@Data
public class AbsensiDTO {
    private Long id_absensi;
    private UserDTO user;
    private String statusAbsensi;
}