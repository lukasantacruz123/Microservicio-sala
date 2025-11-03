package com.proyecto.sala.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.sala.Entidades.Butaca;
import com.proyecto.sala.Entidades.Funcion;
import com.proyecto.sala.Entidades.Sala;
import com.proyecto.sala.Repository.FuncionRepository;
import com.proyecto.sala.Repository.SalaRepository;
import com.proyecto.sala.dto.FuncionDTO;

@Service
public class FuncionServiceImp implements FuncionService {

    @Autowired
    private FuncionRepository funcionRepository;

    @Autowired
    private SalaRepository salaRepository; // Para recuperar filas y capacidad

    @Override
    public Funcion agregarFuncion(FuncionDTO funcionDTO) throws Exception {
        // Convertimos DTO a entidad
        Funcion funcion = funcionDTO.toEntity();

        // Traemos la sala para generar butacas
        Sala sala = salaRepository.findById(funcion.getSalaId())
                .orElseThrow(() -> new Exception("Sala no encontrada"));

        // Generar butacas automáticamente si no vienen en el DTO
        if (funcion.getButacas() == null || funcion.getButacas().isEmpty()) {
            int columnas = sala.getCapacidad() / sala.getFilas();
            List<Butaca> butacas = new ArrayList<>();
            for (int f = 1; f <= sala.getFilas(); f++) {
                for (int n = 1; n <= columnas; n++) {
                    butacas.add(new Butaca(f, n, "disponible", funcion));
                }
            }
            funcion.setButacas(butacas);
        }

        // Guardamos la función con las butacas (CascadeType.ALL)
        return funcionRepository.save(funcion);
    }

    @Override
    public List<Funcion> listarFuncion() throws Exception {
        return funcionRepository.findAll();
    }

    @Override
    public void eliminarFuncion(int id) throws Exception {
        if (!funcionRepository.existsById(id)) {
            throw new Exception("No se encontró la función con id: " + id);
        }
        funcionRepository.deleteById(id);
    }
    
    @Override
    public List<Funcion> obtenerPorPeliculaId(int peliculaId) {
        return funcionRepository.findByPeliculaId(peliculaId);
    }
    
    @Override
    public Funcion obtenerPorId(int id) {
        return funcionRepository.findById(id).orElse(null);
    }

}
