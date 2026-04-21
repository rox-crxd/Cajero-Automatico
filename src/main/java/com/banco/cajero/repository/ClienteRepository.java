package com.banco.cajero.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.banco.cajero.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer>{
	
	Optional<Cliente> findByDni(String dni);
	boolean existsByDni (String dni);
	boolean existsByEmail (String email);

}
