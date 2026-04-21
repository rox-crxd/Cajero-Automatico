package com.banco.cajero.controller;

import com.banco.cajero.dto.request.CuentaRequest;
import com.banco.cajero.dto.response.CuentaResponse;
import com.banco.cajero.service.CuentaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/cuentas")
@RequiredArgsConstructor
public class CuentaController {

    private final CuentaService cuentaService;

    @PostMapping
    public ResponseEntity<CuentaResponse> crear(@Valid @RequestBody CuentaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cuentaService.crear(request));
    }

    @GetMapping("/{numeroCuenta}")
    public ResponseEntity<CuentaResponse> buscarPorNumero(@PathVariable String numeroCuenta) {
        return ResponseEntity.ok(cuentaService.buscarPorNumeroCuenta(numeroCuenta));
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<CuentaResponse>> listarPorCliente(@PathVariable int clienteId) {
        return ResponseEntity.ok(cuentaService.listarPorCliente(clienteId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable int id) {
        cuentaService.desactivar(id);
        return ResponseEntity.noContent().build();
    }
    @PatchMapping("/{id}/activar")
    public ResponseEntity<Void> activar(@PathVariable int id) {
        cuentaService.activar(id);
        return ResponseEntity.noContent().build();
    }
}
