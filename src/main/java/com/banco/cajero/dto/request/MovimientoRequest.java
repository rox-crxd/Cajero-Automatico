package com.banco.cajero.dto.request;

import java.math.BigDecimal;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MovimientoRequest {

	@NotNull(message = "El número de cuenta es obligatorio")
	private String numeroCuenta;
	
	@NotNull(message = "El monto es obligatorio")
	@DecimalMin(value = "0.01", message = "El monto mínimo es S/. 0.01")
	@DecimalMax(value = "10000.00", message = "El monto máximo es S/. 10,000")
	private BigDecimal monto;
	
	private String descripcion;
	
	//Solo para transferencia
	private String numeroCuentaDestino;
}
