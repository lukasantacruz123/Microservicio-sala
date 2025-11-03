package com.proyecto.sala.Entidades;

	import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
	import jakarta.persistence.ManyToOne;
	import jakarta.persistence.JoinColumn;
	import lombok.Data;

	@Entity
	@Data
	public class Butaca {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer id;
	    @Column(name = "fila")
	    private int fila;
	    @Column(name = "numero")
	    private int numero;
	    @Column(name = "estado")
	    private String estado; // "disponible", "ocupada"

	    @ManyToOne
	    @JoinColumn(name = "funcion_id")
	    @JsonBackReference  // <-- Esto indica a Jackson que esta referencia inversa se ignora al serializar
	    private Funcion funcion;

		public Butaca(int fila, int numero, String estado, Funcion funcion) {
			super();
			this.fila = fila;
			this.numero = numero;
			this.estado = estado;
			this.funcion = funcion;
		}
	    
	    
	    public Butaca(){
	    	
	    }
	}


