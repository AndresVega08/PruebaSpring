package com.polizas.pruebaApi.dto;

import com.polizas.pruebaApi.entity.EstadoPoliza;
import com.polizas.pruebaApi.entity.TipoPoliza;
import lombok.Data;

@Data
public class PolizaResponseDTO {

    private Long id;

    private TipoPoliza tipo;

    private EstadoPoliza estado;

    private Double canonMensual;

    private Double prima;

    private Integer vigenciaMeses;
}