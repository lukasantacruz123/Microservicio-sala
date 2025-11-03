package com.proyecto.sala.Entidades;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Funcion {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name = "peliculaId")

	private int peliculaId; 

	@Column(name = "salaId")
	private int salaId;   

	@Column(name = "fecha")
	private LocalDate fecha; 
	
	@Column(name = "hora")
	private LocalTime hora;

	@Column(name = "precio")
	private double precio;
	

	@OneToMany(mappedBy="funcion", cascade = CascadeType.ALL)
	@JsonManagedReference  // <-- Esto permite que Jackson serialice la lista de butacas
	private List<Butaca> butacas;

	public Funcion(int peliculaId, int salaId, LocalDate fecha, LocalTime hora, double precio, List<Butaca> butacas) {
		super();
		this.peliculaId = peliculaId;
		this.salaId = salaId;
		this.fecha = fecha;
		this.hora = hora;
		this.precio = precio;
		this.butacas = butacas;
	}
	
	public Funcion() {
		
	}


	
}


