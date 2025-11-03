package com.proyecto.sala.dto;

import com.proyecto.sala.Entidades.Butaca;
import com.proyecto.sala.Entidades.Funcion;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class ButacaDTO {
	
	
    private Integer id;
    @NotEmpty
    private int fila;
    @NotEmpty
    private int numero;
    @NotEmpty
    private String estado; // "disponible", "ocupada"

    public ButacaDTO(Integer id, int fila, int numero, String estado) {
        this.id = id;
        this.fila = fila;
        this.numero = numero;
        this.estado = estado;
    }


    public ButacaDTO() {}

    
   //   Convierte el DTO a entidad, asignando la función a la que pertenece.
    public Butaca toEntity(Funcion funcion){
    Butaca b = new Butaca(this.fila, this.numero, this.estado, funcion);
    b.setId(this.id); // <-- importante para update
    return b;
}

}
