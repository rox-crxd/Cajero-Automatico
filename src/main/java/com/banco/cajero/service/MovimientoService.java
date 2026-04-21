package com.banco.cajero.service;

import com.banco.cajero.dto.request.MovimientoRequest;
import com.banco.cajero.dto.response.MovimientoResponse;
import java.util.List;

public interface MovimientoService {
    MovimientoResponse depositar(MovimientoRequest request);
    MovimientoResponse retirar(MovimientoRequest request);
    MovimientoResponse transferir(MovimientoRequest request);
    List<MovimientoResponse> listarPorCuenta(String numeroCuenta);
}
