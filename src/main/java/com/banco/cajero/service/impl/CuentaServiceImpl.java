package com.banco.cajero.service.impl;

import com.banco.cajero.dto.request.CuentaRequest;
import com.banco.cajero.dto.response.CuentaResponse;
import com.banco.cajero.entity.Cliente;
import com.banco.cajero.entity.Cuenta;
import com.banco.cajero.exception.ResourceNotFoundException;
import com.banco.cajero.repository.ClienteRepository;
import com.banco.cajero.repository.CuentaRepository;
import com.banco.cajero.service.CuentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CuentaServiceImpl implements CuentaService{
	
	private final CuentaRepository cuentaRepository;
	private final ClienteRepository clienteRepository;
	
	private CuentaResponse mapToResponse(Cuenta cuenta) {
		return CuentaResponse.builder()
				.id(cuenta.getId())
				.numeroCuenta(cuenta.getNumeroCuenta())
				.tipoCuenta(cuenta.getTipoCuenta().name())
				.saldo(cuenta.getSaldo())
				.activa(cuenta.getActiva())
				.fechaApertura(cuenta.getFechaApertura())
				.nombreCliente(cuenta.getCliente().getNombre() + " " + cuenta.getCliente().getApellido())
				.build();
	}
	
	@Override
	public CuentaResponse crear(CuentaRequest request) {
		
		Cliente cliente = clienteRepository.findById(request.getClienteId())
				.orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));
		
		Cuenta.TipoCuenta tipo;
		try {
			
			tipo = Cuenta.TipoCuenta.valueOf(request.getTipoCuenta().toUpperCase());
		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException("Tipo de cuenta inválido. Use: AHORROS o CORRIENTE");
		}
		
        Cuenta cuenta = Cuenta.builder()
                .numeroCuenta(generarNumeroCuenta())
                .tipoCuenta(tipo)
                .saldo(BigDecimal.ZERO)
                .activa(true)
                .cliente(cliente)
                .build();

        return mapToResponse(cuentaRepository.save(cuenta));
	}
    private String generarNumeroCuenta() {
        String numero;
        do {
            numero = String.valueOf((long)(Math.random() * 9_000_000_000L) + 1_000_000_000L);
        } while (cuentaRepository.existsByNumeroCuenta(numero));
        return numero;
    }

	@Override
	public CuentaResponse buscarPorNumeroCuenta(String numeroCuenta) {

        Cuenta cuenta = cuentaRepository.findByNumeroCuenta(numeroCuenta)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada: " + numeroCuenta));
        return mapToResponse(cuenta);
	}

	@Override
	public List<CuentaResponse> listarPorCliente(int clienteId) {
        return cuentaRepository.findByClienteId(clienteId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
	}

	@Override
	public void desactivar(int id) {
        Cuenta cuenta = cuentaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada con ID: " + id));
        cuenta.setActiva(false);
        cuentaRepository.save(cuenta);
	}
	
	@Override
	public void activar(int id) {
	    Cuenta cuenta = cuentaRepository.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada con ID: " + id));
	    cuenta.setActiva(true);
	    cuentaRepository.save(cuenta);
	}

}
