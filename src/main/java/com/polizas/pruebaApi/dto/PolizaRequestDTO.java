package com.polizas.pruebaApi.dto;

import com.polizas.pruebaApi.entity.TipoPoliza;
import lombok.Data;

@Data
public class PolizaRequestDTO {

    private TipoPoliza tipo;

    private Double canonMensual;

    private Double prima;

    private Integer vigenciaMeses;
}