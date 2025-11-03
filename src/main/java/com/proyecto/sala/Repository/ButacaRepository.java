package com.proyecto.sala.Repository;

	import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.sala.Entidades.Butaca;

import java.util.List;

	public interface ButacaRepository extends JpaRepository<Butaca, Integer> {
	    List<Butaca> findByFuncion_Id(int funcionId);
	    
	}


