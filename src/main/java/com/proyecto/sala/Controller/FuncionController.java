package com.proyecto.sala.Controller;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.sala.Entidades.Funcion;
import com.proyecto.sala.Service.FuncionService;
import com.proyecto.sala.dto.FuncionDTO;
import com.proyecto.sala.dto.FuncionDiaDTO;
import com.proyecto.sala.dto.FuncionHorarioDTO;
import com.proyecto.sala.dto.ButacaDTO;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/funcion")
public class FuncionController {

    @Autowired
    private FuncionService funcionService;

    // --- Crear función ---
    @RequestMapping(value = "/agregar", method = RequestMethod.POST)
    public ResponseEntity<FuncionDTO> persistirFuncion(@Valid @RequestBody FuncionDTO funcionDTO) throws Exception {
        // Guardar la función (el servicio genera las butacas automáticamente)
        Funcion funcionGuardada = funcionService.agregarFuncion(funcionDTO);

        // Convertir la entidad guardada a DTO con butacas
        FuncionDTO dtoRespuesta = mapToDTO(funcionGuardada);

        return new ResponseEntity<>(dtoRespuesta, HttpStatus.CREATED);
    }
    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public ResponseEntity<FuncionDTO> obtenerFuncionPorId(@PathVariable int id) throws Exception {
        Funcion funcion = funcionService.obtenerPorId(id); // Necesitás este método en el service
        if (funcion == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(mapToDTO(funcion), HttpStatus.OK);
    }


    
    @RequestMapping(value = "/pelicula/{peliculaId}", method = RequestMethod.GET)
    public ResponseEntity<List<FuncionDiaDTO>> obtenerFuncionesPorPelicula(@PathVariable int peliculaId) throws Exception {

        List<Funcion> funciones = funcionService.obtenerPorPeliculaId(peliculaId);

        // Agrupar por fecha
        Map<LocalDate, List<Funcion>> funcionesPorFecha = funciones.stream()
                .collect(Collectors.groupingBy(Funcion::getFecha));

        // Convertir a DTO para Angular
        List<FuncionDiaDTO> resultado = funcionesPorFecha.entrySet().stream()
                .map(entry -> new FuncionDiaDTO(
                        entry.getKey(),
                        entry.getValue().stream()
                            .map(f -> new FuncionHorarioDTO(
                            		f.getId(),      
                                    f.getHora(),
                                    f.getPrecio(),
                                    calcularColor(f)
                            ))
                            .toList()
                ))
                .sorted(Comparator.comparing(FuncionDiaDTO::getFecha))
                .toList();

        return ResponseEntity.ok(resultado);
    }
    

    
    // --- Listar todas las funciones ---
    @RequestMapping(value = "/mostrar", method = RequestMethod.GET)
    public ResponseEntity<List<FuncionDTO>> getFuncion() throws Exception {
        List<FuncionDTO> dtos = funcionService.listarFuncion().stream()
                .map(this::mapToDTO)
                .toList();

        return new ResponseEntity<>(dtos, HttpStatus.OK);
    }

    // --- Eliminar función por ID ---
    @RequestMapping(value = "/eliminar/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Void> eliminarFuncion(@PathVariable int id) throws Exception {
        funcionService.eliminarFuncion(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // --- Método privado para mapear Función a FuncionDTO ---
    private FuncionDTO mapToDTO(Funcion funcion) {
        FuncionDTO dto = new FuncionDTO();
        dto.setId(funcion.getId());
        dto.setPeliculaId(funcion.getPeliculaId());
        dto.setSalaId(funcion.getSalaId());
        dto.setFecha(funcion.getFecha());
        dto.setHora(funcion.getHora());
        dto.setPrecio(funcion.getPrecio());

        if (funcion.getButacas() != null) {
            List<ButacaDTO> butacas = funcion.getButacas().stream()
                    .map(b -> {
                        ButacaDTO bDTO = new ButacaDTO(b.getId(),b.getFila(), b.getNumero(), b.getEstado());
                        bDTO.setId(b.getId()); // <-- Aquí asignamos el ID real
                        return bDTO;
                    })
                    .toList();
            dto.setButacas(butacas);
        }

        return dto;
    }

    
    String calcularColor(Funcion f) {
        int total = f.getButacas().size();
        int libres = (int) f.getButacas().stream()
                        .filter(b -> b.getEstado().equals("disponible"))
                        .count();
        double porcentaje = (libres*100.0)/total;

        if(porcentaje>60) return "green";
        else if(porcentaje>30) return "yellow";
        else if(porcentaje>0) return "red";
        else return "gray";
    }

    
}
