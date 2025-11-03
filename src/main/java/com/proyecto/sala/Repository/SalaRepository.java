package com.proyecto.sala.Repository;

import com.proyecto.sala.Entidades.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalaRepository extends JpaRepository<Sala, Integer> {
    // Opcional: métodos personalizados
    // Ejemplo: buscar sala por número
    // Optional<Sala> findByNumero(int numero);
}
