package com.proyecto.sala.dto;

import java.time.LocalTime;

import lombok.Data;


@Data
public class FuncionHorarioDTO {
	private int funcionId;   
	private LocalTime hora;
    private double precio;
    private String color; // "green", "yellow", "red", "gray"
	public FuncionHorarioDTO(int funcionId, LocalTime hora, double precio, String color) {
		super();
		  this.funcionId = funcionId;
		this.hora = hora;
		this.precio = precio;
		this.color = color;
	}
    
    
    public FuncionHorarioDTO() {
    	
    }
    
}



