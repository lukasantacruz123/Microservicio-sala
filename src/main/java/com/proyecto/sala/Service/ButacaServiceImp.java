package com.proyecto.sala.Service;
	import org.springframework.stereotype.Service;

import com.proyecto.sala.Entidades.Butaca;
import com.proyecto.sala.Repository.ButacaRepository;

import org.springframework.beans.factory.annotation.Autowired;
	import java.util.List;

	@Service
	public class ButacaServiceImp implements ButacaService {

	    @Autowired
	    private ButacaRepository butacaRepository;

	    @Override
	    public List<Butaca> listarButacasPorFuncion(int funcionId) {
	        return butacaRepository.findByFuncion_Id(funcionId);
	    }

	    @Override
	    public Butaca actualizarEstado(Butaca butaca) {
	        return butacaRepository.save(butaca);
	    }
	}



