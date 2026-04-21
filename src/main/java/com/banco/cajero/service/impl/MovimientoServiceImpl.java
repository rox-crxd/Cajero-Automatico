package com.banco.cajero.service.impl;

import com.banco.cajero.dto.request.MovimientoRequest;
import com.banco.cajero.dto.response.MovimientoResponse;
import com.banco.cajero.entity.Cuenta;
import com.banco.cajero.entity.Movimiento;
import com.banco.cajero.exception.ResourceNotFoundException;
import com.banco.cajero.exception.SaldoInsuficienteException;
import com.banco.cajero.repository.CuentaRepository;
import com.banco.cajero.repository.MovimientoRepository;
import com.banco.cajero.service.MovimientoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MovimientoServiceImpl implements MovimientoService {
	
	private final MovimientoRepository movimientoRepository;
	private final CuentaRepository cuentaRepository;
	
    private MovimientoResponse mapToResponse(Movimiento m) {
        return MovimientoResponse.builder()
                .id(m.getId())
                .tipoMovimiento(m.getTipoMovimiento().name())
                .monto(m.getMonto())
                .saldoAnterior(m.getSaldoAnterior())
                .saldoPosterior(m.getSaldoPosterior())
                .descripcion(m.getDescripcion())
                .fechaMovimiento(m.getFechaMovimiento())
                .numeroCuenta(m.getCuenta().getNumeroCuenta())
                .cuentaDestino(m.getCuentaDestino())
                .build();
    }

	@Override
	@Transactional
	public MovimientoResponse depositar(MovimientoRequest request) {
		Cuenta cuenta = obtenerCuentaActiva(request.getNumeroCuenta());

		BigDecimal saldoAnterior = cuenta.getSaldo();
		BigDecimal saldoPosterior = saldoAnterior.add(request.getMonto());

		cuenta.setSaldo(saldoPosterior);
		cuentaRepository.save(cuenta);

		Movimiento movimiento = Movimiento.builder().tipoMovimiento(Movimiento.TipoMovimiento.DEPOSITO)
				.monto(request.getMonto()).saldoAnterior(saldoAnterior).saldoPosterior(saldoPosterior)
				.descripcion(request.getDescripcion() != null ? request.getDescripcion() : "Depósito").cuenta(cuenta)
				.build();

		return mapToResponse(movimientoRepository.save(movimiento));
	}

	@Override
	@Transactional
	public MovimientoResponse retirar(MovimientoRequest request) {
		Cuenta cuenta = obtenerCuentaActiva(request.getNumeroCuenta());

		if (cuenta.getSaldo().compareTo(request.getMonto()) < 0) {
			throw new SaldoInsuficienteException("Saldo insuficiente. Saldo actual: S/. " + cuenta.getSaldo());
		}

		BigDecimal saldoAnterior = cuenta.getSaldo();
		BigDecimal saldoPosterior = saldoAnterior.subtract(request.getMonto());

		cuenta.setSaldo(saldoPosterior);
		cuentaRepository.save(cuenta);

		Movimiento movimiento = Movimiento.builder().tipoMovimiento(Movimiento.TipoMovimiento.RETIRO)
				.monto(request.getMonto()).saldoAnterior(saldoAnterior).saldoPosterior(saldoPosterior)
				.descripcion(request.getDescripcion() != null ? request.getDescripcion() : "Retiro").cuenta(cuenta)
				.build();

		return mapToResponse(movimientoRepository.save(movimiento));
	}

	@Override
	@Transactional
	public MovimientoResponse transferir(MovimientoRequest request) {
		if (request.getNumeroCuentaDestino() == null || request.getNumeroCuentaDestino().isBlank()) {
			throw new IllegalArgumentException("Debe indicar la cuenta destino para la transferencia");
		}
		if (request.getNumeroCuenta().equals(request.getNumeroCuentaDestino())) {
			throw new IllegalArgumentException("La cuenta origen y destino no pueden ser la misma");
		}

		Cuenta cuentaOrigen = obtenerCuentaActiva(request.getNumeroCuenta());
		Cuenta cuentaDestino = obtenerCuentaActiva(request.getNumeroCuentaDestino());

		if (cuentaOrigen.getSaldo().compareTo(request.getMonto()) < 0) {
			throw new SaldoInsuficienteException(
					"Saldo insuficiente para la transferencia. Saldo actual: S/. " + cuentaOrigen.getSaldo());
		}

		BigDecimal saldoOrigenAnterior = cuentaOrigen.getSaldo();
		BigDecimal saldoOrigenPosterior = saldoOrigenAnterior.subtract(request.getMonto());
		cuentaOrigen.setSaldo(saldoOrigenPosterior);
		cuentaRepository.save(cuentaOrigen);

		BigDecimal saldoDestinoAnterior = cuentaDestino.getSaldo();
		BigDecimal saldoDestinoPosterior = saldoDestinoAnterior.add(request.getMonto());
		cuentaDestino.setSaldo(saldoDestinoPosterior);
		cuentaRepository.save(cuentaDestino);

		Movimiento movOrigen = Movimiento.builder().tipoMovimiento(Movimiento.TipoMovimiento.TRANSFERENCIA_ENVIADA)
				.monto(request.getMonto()).saldoAnterior(saldoOrigenAnterior).saldoPosterior(saldoOrigenPosterior)
				.descripcion("Transferencia a cuenta: " + cuentaDestino.getNumeroCuenta())
				.cuentaDestino(cuentaDestino.getNumeroCuenta()).cuenta(cuentaOrigen).build();
		movimientoRepository.save(movOrigen);

		Movimiento movDestino = Movimiento.builder().tipoMovimiento(Movimiento.TipoMovimiento.TRANSFERENCIA_RECIBIDA)
				.monto(request.getMonto()).saldoAnterior(saldoDestinoAnterior).saldoPosterior(saldoDestinoPosterior)
				.descripcion("Transferencia recibida de cuenta: " + cuentaOrigen.getNumeroCuenta())
				.cuentaDestino(cuentaOrigen.getNumeroCuenta()).cuenta(cuentaDestino).build();
		movimientoRepository.save(movDestino);

		return mapToResponse(movOrigen);
	}

	@Override
	public List<MovimientoResponse> listarPorCuenta(String numeroCuenta) {
		return movimientoRepository.findByCuentaNumeroCuentaOrderByFechaMovimientoDesc(numeroCuenta).stream()
				.map(this::mapToResponse).collect(Collectors.toList());
	}

	private Cuenta obtenerCuentaActiva(String numeroCuenta) {
		Cuenta cuenta = cuentaRepository.findByNumeroCuenta(numeroCuenta)
				.orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada: " + numeroCuenta));
		if (!cuenta.getActiva()) {
			throw new IllegalArgumentException("La cuenta está desactivada: " + numeroCuenta);
		}
		return cuenta;
	}

}
