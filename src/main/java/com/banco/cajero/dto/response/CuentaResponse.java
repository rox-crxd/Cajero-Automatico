package com.banco.cajero.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CuentaResponse {

	private int id;
	private String numeroCuenta;
	private String tipoCuenta;
	private BigDecimal saldo;
	private Boolean activa;
	private LocalDateTime fechaApertura;
	private String nombreCliente;
	
}
