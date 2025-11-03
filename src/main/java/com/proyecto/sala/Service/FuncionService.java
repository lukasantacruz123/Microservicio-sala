package com.proyecto.sala.Service;

import java.util.List;
import com.proyecto.sala.Entidades.Funcion;
import com.proyecto.sala.dto.FuncionDTO;

public interface FuncionService {

    // Crear función con butacas
    public Funcion agregarFuncion(FuncionDTO funcionDTO) throws Exception;

    // Listar todas las funciones
    public List<Funcion> listarFuncion() throws Exception;

    // Eliminar función por ID
    public void eliminarFuncion(int id) throws Exception;
    
    List<Funcion> obtenerPorPeliculaId(int peliculaId) throws Exception;
    
    Funcion obtenerPorId(int id);

}
