package com.banco.cajero.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.banco.cajero.entity.Cuenta;

public interface CuentaRepository extends JpaRepository<Cuenta, Integer>{
	
	Optional<Cuenta> findByNumeroCuenta(String numeroCuenta);
	List<Cuenta> findByClienteId(int clienteId);
	boolean existsByNumeroCuenta(String numeroCuenta);

}
