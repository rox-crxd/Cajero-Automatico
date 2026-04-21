package com.banco.cajero.controller;

import com.banco.cajero.dto.request.MovimientoRequest;
import com.banco.cajero.dto.response.MovimientoResponse;
import com.banco.cajero.service.MovimientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/movimientos")
@RequiredArgsConstructor
public class MovimientoController {

	private final MovimientoService movimientoService;

    @PostMapping("/deposito")
    public ResponseEntity<MovimientoResponse> depositar(@Valid @RequestBody MovimientoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimientoService.depositar(request));
    }

    @PostMapping("/retiro")
    public ResponseEntity<MovimientoResponse> retirar(@Valid @RequestBody MovimientoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimientoService.retirar(request));
    }

    @PostMapping("/transferencia")
    public ResponseEntity<MovimientoResponse> transferir(@Valid @RequestBody MovimientoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimientoService.transferir(request));
    }

    @GetMapping("/cuenta/{numeroCuenta}")
    public ResponseEntity<List<MovimientoResponse>> listarPorCuenta(@PathVariable String numeroCuenta) {
        return ResponseEntity.ok(movimientoService.listarPorCuenta(numeroCuenta));
    }
	
}
