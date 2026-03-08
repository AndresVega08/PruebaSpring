package com.polizas.pruebaApi.controller;

import com.polizas.pruebaApi.dto.PolizaRequestDTO;
import com.polizas.pruebaApi.dto.PolizaResponseDTO;
import com.polizas.pruebaApi.entity.*;
import com.polizas.pruebaApi.service.PolizaService;
import org.springframework.web.bind.annotation.*;
import com.polizas.pruebaApi.service.RiesgoService;
import com.polizas.pruebaApi.dto.RiesgoResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/polizas")
public class PolizaController {

    private final PolizaService polizaService;
    private final RiesgoService riesgoService;

    public PolizaController(PolizaService polizaService, RiesgoService riesgoService) {
        this.polizaService = polizaService;
        this.riesgoService = riesgoService;
    }

    @GetMapping("/{id}/riesgos")
    public List<RiesgoResponseDTO> obtenerRiesgos(@PathVariable Long id) {
        return riesgoService.obtenerRiesgosPorPoliza(id);
    }

    @GetMapping
    public List<PolizaResponseDTO> listarPolizas(
            @RequestParam TipoPoliza tipo,
            @RequestParam EstadoPoliza estado) {

        return polizaService.listarPolizas(tipo, estado);
    }

    @PostMapping
    public PolizaResponseDTO crearPoliza(@RequestBody PolizaRequestDTO dto) {
        return polizaService.crearPoliza(dto);
    }

    @PostMapping("/{id}/renovar")
    public PolizaResponseDTO renovarPoliza(@PathVariable Long id) {

        double ipc = 0.05;

        return polizaService.renovarPoliza(id, ipc);
    }

    @PostMapping("/{id}/cancelar")
    public PolizaResponseDTO cancelarPoliza(@PathVariable Long id) {

        return polizaService.cancelarPoliza(id);
    }
}