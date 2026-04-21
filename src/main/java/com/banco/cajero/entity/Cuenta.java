package com.banco.cajero.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.ManyToAny;
import org.ietf.jgss.Oid;

import jakarta.persistence.CascadeType;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table (name = "cuentas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cuenta {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name = "numero_cuenta", unique = true, nullable = false)
	private String numeroCuenta;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "tipo_cuenta", nullable = false)
	private TipoCuenta tipoCuenta;
	
	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal saldo = BigDecimal.ZERO;
	
	private Boolean activa = true;
	
	@Column(name = "fecha_apertura")
	private LocalDateTime fechaApertura;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "cliente_id", nullable = false)
	private Cliente cliente;
	
	@OneToMany(mappedBy = "cuenta", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<Movimiento> movimientos;
	
	@PrePersist
	public void prePersist() {
		this.fechaApertura = LocalDateTime.now();
	}
	
	public enum TipoCuenta{
		AHORROS, CORRIENTE
	}
	
}
