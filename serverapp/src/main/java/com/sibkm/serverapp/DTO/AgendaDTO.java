package com.sibkm.serverapp.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AgendaDTO {

    private Long idAgenda;
    private String judulAgenda;
    private String agenda;
    private String tahunAjaran;
}
