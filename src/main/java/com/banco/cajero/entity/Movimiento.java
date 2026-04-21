package com.banco.cajero.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "movimientos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Movimiento {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "tipo_movimiento", nullable = false)
	private TipoMovimiento tipoMovimiento;
	
	@Column(nullable = false, precision = 12, scale = 2) // Columna obligatoria, con número decimal (12 dígitos, 2 decimales)
	private BigDecimal monto;
	
	@Column(name = "salgo_anterior", precision = 12, scale = 2)
	private BigDecimal saldoAnterior;
	
	@Column(name = "saldo_posterior", precision = 12, scale = 2)
	private BigDecimal saldoPosterior;
	
	private String descripcion;
	
	@Column(name = "fecha_movimiento")
	private LocalDateTime fechaMovimiento;
	
	@ManyToOne(fetch = FetchType.LAZY) // Muchos a uno; LAZY = se carga solo cuando se necesita
	@JoinColumn(name = "cuenta_id", nullable = false) // Define la columna FK (clave foránea) obligatoria
	private Cuenta cuenta;
	
	// Para transferencias: número de cuenta destino
	@Column(name = "cuenta_destino")
	private String cuentaDestino;
	
	@PrePersist
	public void prePersist() {
		this.fechaMovimiento = LocalDateTime.now();
	}
	
	public enum TipoMovimiento{ // Enum = lista fija de valores (ej: INGRESO, EGRESO)
		DEPOSITO, RETIRO, TRANSFERENCIA_ENVIADA, TRANSFERENCIA_RECIBIDA
	}
	
}
