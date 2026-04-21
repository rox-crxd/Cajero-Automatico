package com.banco.cajero.service;

import com.banco.cajero.dto.request.CuentaRequest;
import com.banco.cajero.dto.response.CuentaResponse;
import java.util.List;

public interface CuentaService {
    CuentaResponse crear(CuentaRequest request);
    CuentaResponse buscarPorNumeroCuenta(String numeroCuenta);
    List<CuentaResponse> listarPorCliente(int clienteId);
    void desactivar(int id);
    void activar(int id);

}