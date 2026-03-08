package com.polizas.pruebaApi.service;

import com.polizas.pruebaApi.dto.RiesgoRequestDTO;
import com.polizas.pruebaApi.dto.RiesgoResponseDTO;
import com.polizas.pruebaApi.entity.*;
import com.polizas.pruebaApi.repo.*;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RiesgoService {

    private final RiesgoRepository riesgoRepository;
    private final PolizaRepository polizaRepository;

    public RiesgoService(RiesgoRepository riesgoRepository,
                         PolizaRepository polizaRepository) {
        this.riesgoRepository = riesgoRepository;
        this.polizaRepository = polizaRepository;
    }

    public List<RiesgoResponseDTO> obtenerRiesgosPorPoliza(Long polizaId) {

        return riesgoRepository.findByPolizaId(polizaId)
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public RiesgoResponseDTO agregarRiesgo(Long polizaId, RiesgoRequestDTO dto) {

        Poliza poliza = polizaRepository.findById(polizaId)
                .orElseThrow(() -> new RuntimeException("Poliza no encontrada"));

        if (poliza.getTipo() != TipoPoliza.COLECTIVA) {
            throw new RuntimeException("Solo las pólizas colectivas pueden agregar riesgos");
        }

        if (poliza.getTipo() == TipoPoliza.INDIVIDUAL &&
                poliza.getRiesgos() != null &&
                !poliza.getRiesgos().isEmpty()) {

            throw new RuntimeException("Una poliza individual solo puede tener un riesgo");
        }

        Riesgo riesgo = new Riesgo();
        riesgo.setDescripcion(dto.getDescripcion());
        riesgo.setEstado("ACTIVO");
        riesgo.setPoliza(poliza);

        Riesgo guardado = riesgoRepository.save(riesgo);

        return convertirADTO(guardado);
    }

    public RiesgoResponseDTO cancelarRiesgo(Long id) {

        Riesgo riesgo = riesgoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Riesgo no encontrado"));

        riesgo.setEstado("CANCELADO");

        Riesgo guardado = riesgoRepository.save(riesgo);

        return convertirADTO(guardado);
    }

    private RiesgoResponseDTO convertirADTO(Riesgo riesgo) {

        RiesgoResponseDTO dto = new RiesgoResponseDTO();

        dto.setId(riesgo.getId());
        dto.setDescripcion(riesgo.getDescripcion());
        dto.setEstado(riesgo.getEstado());

        return dto;
    }
}