package com.proyecto.sala.Service;

import java.util.List;

import com.proyecto.sala.Entidades.Sala;
import com.proyecto.sala.dto.SalaDTO;

public interface SalaService {

    
	public Sala agregarSala(SalaDTO salaDTO ) throws Exception;


    List<Sala> listarSala() throws Exception;

    Sala buscarPorId(int id) throws Exception;

	
	}



