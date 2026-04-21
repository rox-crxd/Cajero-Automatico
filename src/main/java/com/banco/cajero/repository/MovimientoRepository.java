package com.banco.cajero.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.banco.cajero.entity.Movimiento;

public interface MovimientoRepository extends JpaRepository<Movimiento, Integer>{
	
	List<Movimiento> findByCuentaIdOrderByFechaMovimientoDesc(int cuentaId);
	List<Movimiento> findByCuentaNumeroCuentaOrderByFechaMovimientoDesc(String numeroCuenta);
	
}
