package com.proyecto.sala.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.sala.Entidades.Sala;
import com.proyecto.sala.Repository.SalaRepository;
import com.proyecto.sala.dto.SalaDTO;

@Service
public class SalaServiceImp implements SalaService {

    @Autowired
    private SalaRepository salaRepository;
    
    
    @Override
	public Sala agregarSala(SalaDTO salaDTO) throws Exception {
	    Sala sala = salaDTO.toEntity();  
	    return salaRepository.save(sala);   
	}

    @Override
    public List<Sala> listarSala() throws Exception {
        return salaRepository.findAll();
    }

    @Override
    public Sala buscarPorId(int id) throws Exception {
        return salaRepository.findById(id)
            .orElseThrow(() -> new Exception("No se encontró la sala con id: " + id));
    }

  


}
