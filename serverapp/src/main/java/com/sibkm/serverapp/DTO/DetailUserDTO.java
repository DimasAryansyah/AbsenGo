package com.sibkm.serverapp.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetailUserDTO {

    private Long id_detail_user;
    private String namaDepan;
    private String namaBelakang;
}
