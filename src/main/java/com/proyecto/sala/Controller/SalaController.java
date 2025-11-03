package com.proyecto.sala.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;


import com.proyecto.sala.Entidades.*;
import com.proyecto.sala.dto.*;
import com.proyecto.sala.Service.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/sala")
public class SalaController {

    @Autowired
    private SalaService salaService;
  
    @RequestMapping(value="/agregar", method={RequestMethod.POST})
	public ResponseEntity<SalaDTO> persistirSala (@Valid @RequestBody SalaDTO salaDTO ) throws Exception{
		
		salaService.agregarSala(salaDTO);

		return new ResponseEntity<SalaDTO>(salaDTO, HttpStatus.CREATED);
	}

	@RequestMapping(value="/mostrar", method=RequestMethod.GET)
	public ResponseEntity<List<Sala>> getSalas() throws Exception {
	    List<Sala> salas = salaService.listarSala();
	    return new ResponseEntity<>(salas, HttpStatus.OK);
	    
	}
	
	  @RequestMapping(value = "/mostrar/{id}", method = RequestMethod.GET)
	      public ResponseEntity<Sala> mostrarSala(@PathVariable("id") int id) throws Exception {
	          Sala sala = salaService.buscarPorId(id);
	          if (sala != null) {
	              return new ResponseEntity<>(sala, HttpStatus.OK);
	          }
	          return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	      }

	      // Mostrar asientos disponibles de una sala
	  /*    @RequestMapping(value = "/{id}/asientos", method = RequestMethod.GET)
	      public ResponseEntity<List<String>> mostrarAsientos(@PathVariable("id") int id) throws Exception {
	          List<String> asientos = salaService.obtenerAsientosDisponibles(id);
	          if (asientos != null) {
	              return new ResponseEntity<>(asientos, HttpStatus.OK);
	          }
	          return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	      } */

	}
 
