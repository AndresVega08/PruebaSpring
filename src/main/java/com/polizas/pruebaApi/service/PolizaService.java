package com.polizas.pruebaApi.service;

import com.polizas.pruebaApi.dto.PolizaRequestDTO;
import com.polizas.pruebaApi.dto.PolizaResponseDTO;
import com.polizas.pruebaApi.entity.*;
import com.polizas.pruebaApi.repo.PolizaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PolizaService {

    private final PolizaRepository polizaRepository;

    public PolizaService(PolizaRepository polizaRepository) {
        this.polizaRepository = polizaRepository;
    }

    public List<PolizaResponseDTO> listarPolizas(TipoPoliza tipo, EstadoPoliza estado) {

        return polizaRepository.findByTipoAndEstado(tipo, estado)
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public PolizaResponseDTO crearPoliza(PolizaRequestDTO dto) {

        Poliza poliza = new Poliza();

        poliza.setTipo(dto.getTipo());
        poliza.setCanonMensual(dto.getCanonMensual());
        poliza.setPrima(dto.getPrima());
        poliza.setVigenciaMeses(dto.getVigenciaMeses());
        poliza.setEstado(EstadoPoliza.ACTIVA);

        Poliza guardada = polizaRepository.save(poliza);

        return convertirADTO(guardada);
    }

    public PolizaResponseDTO renovarPoliza(Long id, double ipc) {

        Poliza poliza = polizaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Poliza no encontrada"));

        if (poliza.getEstado() == EstadoPoliza.CANCELADA) {
            throw new RuntimeException("No se puede renovar una poliza cancelada");
        }

        poliza.setCanonMensual(poliza.getCanonMensual() * (1 + ipc));
        poliza.setPrima(poliza.getPrima() * (1 + ipc));
        poliza.setEstado(EstadoPoliza.RENOVADA);

        Poliza guardada = polizaRepository.save(poliza);

        return convertirADTO(guardada);
    }

    public PolizaResponseDTO cancelarPoliza(Long id) {

        Poliza poliza = polizaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Poliza no encontrada"));

        poliza.setEstado(EstadoPoliza.CANCELADA);

        if (poliza.getRiesgos() != null) {
            poliza.getRiesgos().forEach(r -> r.setEstado("CANCELADO"));
        }

        Poliza guardada = polizaRepository.save(poliza);

        return convertirADTO(guardada);
    }

    private PolizaResponseDTO convertirADTO(Poliza poliza) {

        PolizaResponseDTO dto = new PolizaResponseDTO();

        dto.setId(poliza.getId());
        dto.setTipo(poliza.getTipo());
        dto.setEstado(poliza.getEstado());
        dto.setCanonMensual(poliza.getCanonMensual());
        dto.setPrima(poliza.getPrima());
        dto.setVigenciaMeses(poliza.getVigenciaMeses());

        return dto;
    }
}