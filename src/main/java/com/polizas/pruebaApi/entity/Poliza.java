package com.polizas.pruebaApi.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
public class Poliza {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TipoPoliza tipo;

    @Enumerated(EnumType.STRING)
    private EstadoPoliza estado;

    private Double canonMensual;

    private Double prima;

    private Integer vigenciaMeses;

    @OneToMany(mappedBy = "poliza", cascade = CascadeType.ALL)
    private List<Riesgo> riesgos;
}