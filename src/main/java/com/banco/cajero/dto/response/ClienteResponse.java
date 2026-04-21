package com.banco.cajero.dto.response;

import java.time.LocalDateTime;
import java.util.List;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ClienteResponse {
	
	private int id;
	private String dni;
	private String nombre;
	private String apellido;
	private String email;
	private String telefono;
	private Boolean activo;
	private LocalDateTime fechaRegistro;
	private List<CuentaResponse> cuentas;
	

}
