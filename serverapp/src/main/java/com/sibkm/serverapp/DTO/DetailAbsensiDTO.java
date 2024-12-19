package com.sibkm.serverapp.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetailAbsensiDTO {

    private Long id_absensi;
    private String keterangan;
    private String jam;
    private UserDTO user;
}