package com.proyecto.sala.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.proyecto.sala.Entidades.Funcion;
import com.proyecto.sala.Entidades.Butaca;

import lombok.Data;

@Data
public class FuncionDTO {

    private int id;
    private int peliculaId;
    private int salaId;
    private LocalDate fecha;       // Ej: 2025-10-21
    private LocalTime hora;        // Ej: 19:30
    private double precio;

    private List<ButacaDTO> butacas;

    public FuncionDTO(int peliculaId, int salaId, LocalDate fecha, LocalTime hora, double precio,
                      List<ButacaDTO> butacas) {
        this.peliculaId = peliculaId;
        this.salaId = salaId;
        this.fecha = fecha;
        this.hora = hora;
        this.precio = precio;
        this.butacas = butacas;
    }

    public FuncionDTO() {}

    /**
     * Convierte el DTO a entidad Funcion, convirtiendo también sus butacas.
     */
    public Funcion toEntity() {
        // Creamos la función sin butacas inicialmente
        Funcion funcion = new Funcion(this.peliculaId, this.salaId, this.fecha, this.hora, this.precio, null);

        // Convertimos los DTOs de butaca a entidades, asignando la función
        if (this.butacas != null) {
            List<Butaca> listButacas = this.butacas.stream()
                .map(b -> b.toEntity(funcion))
                .toList();
            funcion.setButacas(listButacas);
        }

        return funcion;
    }
}
