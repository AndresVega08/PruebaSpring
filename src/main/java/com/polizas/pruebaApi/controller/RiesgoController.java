package com.polizas.pruebaApi.controller;

import com.polizas.pruebaApi.dto.RiesgoRequestDTO;
import com.polizas.pruebaApi.dto.RiesgoResponseDTO;
import com.polizas.pruebaApi.service.RiesgoService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/riesgos")
public class RiesgoController {

    private final RiesgoService riesgoService;

    public RiesgoController(RiesgoService riesgoService) {
        this.riesgoService = riesgoService;
    }

    @GetMapping("/poliza/{polizaId}")
    public List<RiesgoResponseDTO> obtenerRiesgos(@PathVariable Long polizaId) {

        return riesgoService.obtenerRiesgosPorPoliza(polizaId);
    }

    @PostMapping("/poliza/{polizaId}")
    public RiesgoResponseDTO agregarRiesgo(
            @PathVariable Long polizaId,
            @RequestBody RiesgoRequestDTO dto) {

        return riesgoService.agregarRiesgo(polizaId, dto);
    }

    @PostMapping("/{id}/cancelar")
    public RiesgoResponseDTO cancelarRiesgo(@PathVariable Long id) {

        return riesgoService.cancelarRiesgo(id);
    }
}