package com.proyecto.sala.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.sala.Entidades.Funcion;


public interface FuncionRepository extends JpaRepository<Funcion, Integer>  {

	List<Funcion> findByPeliculaId(int peliculaId);

}
