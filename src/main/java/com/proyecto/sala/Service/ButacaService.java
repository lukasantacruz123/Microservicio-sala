package com.proyecto.sala.Service;


	import java.util.List;

import com.proyecto.sala.Entidades.Butaca;

	public interface ButacaService {
	    List<Butaca> listarButacasPorFuncion(int funcionId);
	    Butaca actualizarEstado(Butaca butaca); // para reservar
 
	}

