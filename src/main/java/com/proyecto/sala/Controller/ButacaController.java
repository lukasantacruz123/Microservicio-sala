package com.proyecto.sala.Controller;

	import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proyecto.sala.Entidades.Butaca;
import com.proyecto.sala.Repository.ButacaRepository;
import com.proyecto.sala.Service.ButacaService;
import com.proyecto.sala.dto.ButacaDTO;

import java.util.List;

	@RestController
	@RequestMapping("/butaca")
	public class ButacaController {

	    @Autowired
	    private ButacaService butacaService;

	    @Autowired
	    private ButacaRepository butacaRepository; // <-
	    
	    @GetMapping("/funcion/{funcionId}")
	    public ResponseEntity<List<ButacaDTO>> obtenerButacasPorFuncion(@PathVariable int funcionId) throws Exception {
	        List<ButacaDTO> butacas = butacaService.listarButacasPorFuncion(funcionId)
	                .stream()
	                .map(b -> new ButacaDTO(b.getId(), b.getFila(), b.getNumero(), b.getEstado()))
	                .toList();
	        return ResponseEntity.ok(butacas);
	    }

	    
	    @PutMapping("/actualizar")
	    public ResponseEntity<Butaca> actualizar(@RequestBody Butaca butaca){
	        if(butaca.getId() == null){
	            return ResponseEntity.badRequest().build();
	        }

	        Butaca existente = butacaRepository.findById(butaca.getId())
	                              .orElseThrow(() -> new RuntimeException("Butaca no encontrada"));

	        existente.setEstado(butaca.getEstado());
	        Butaca actualizada = butacaRepository.save(existente);
	        return ResponseEntity.ok(actualizada);
	    }
}
	
