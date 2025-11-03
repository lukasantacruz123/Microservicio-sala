package com.proyecto.sala.Entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

	@Entity
	@Data
	public class Sala {
		
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private int id;

		@Column(name = "capacidad")
		private int capacidad;

		@Column(name = "filas")
		private int filas;

		@Column(name = "numero")
		private int numero;
		
		@Column(name = "estado")
		private String estado;

		
		public Sala(int capacidad, int filas, int numero, String estado) {
			super();
			this.capacidad = capacidad;
			this.filas = filas;
			this.numero = numero;
			this.estado = estado;
		}
	
		public Sala(){
			
		}



		
	}

