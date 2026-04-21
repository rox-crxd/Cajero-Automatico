package com.banco.cajero.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CuentaRequest {

	@NotNull(message = "El ID del cliente es obligatorio")
	private int clienteId;
	
	@NotNull(message = "El tipo de cuenta es obligatorio")
	private String tipoCuenta; //"Ahorros" o "Corriente"
	
}
