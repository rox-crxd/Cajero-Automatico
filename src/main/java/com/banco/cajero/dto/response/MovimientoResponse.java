package com.banco.cajero.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MovimientoResponse {

	private int id;
	private String tipoMovimiento;
	private BigDecimal monto;
	private BigDecimal saldoAnterior;
	private BigDecimal saldoPosterior;
	private String descripcion;
	private LocalDateTime fechaMovimiento;
	private String numeroCuenta;
	private String cuentaDestino;
	
}
