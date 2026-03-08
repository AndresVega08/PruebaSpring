package com.polizas.pruebaApi.repo;

import com.polizas.pruebaApi.entity.Poliza;
import com.polizas.pruebaApi.entity.EstadoPoliza;
import com.polizas.pruebaApi.entity.TipoPoliza;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PolizaRepository extends JpaRepository<Poliza, Long> {

    List<Poliza> findByTipoAndEstado(TipoPoliza tipo, EstadoPoliza estado);

}