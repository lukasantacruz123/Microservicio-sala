
package com.proyecto.sala.dto;

import java.time.LocalDate;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class FuncionDiaDTO {
	
    private LocalDate fecha;
    private List<FuncionHorarioDTO> horarios;
    
    
	public FuncionDiaDTO(LocalDate fecha, List<FuncionHorarioDTO> horarios) {
		super();
		this.fecha = fecha;
		this.horarios = horarios;
	}


 public FuncionDiaDTO() {
	 
 }

}
