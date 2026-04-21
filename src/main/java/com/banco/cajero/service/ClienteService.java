package com.banco.cajero.service;

import com.banco.cajero.dto.request.ClienteRequest;
import com.banco.cajero.dto.request.LoginRequest;
import com.banco.cajero.dto.response.ClienteResponse;
import java.util.List;
import com.banco.cajero.dto.request.ClienteUpdateRequest;

public interface ClienteService {

    ClienteResponse registrar(ClienteRequest request);
    ClienteResponse buscarPorDni(String dni);
    ClienteResponse buscarPorId(int id);
    List<ClienteResponse> listarTodos();
    ClienteResponse actualizar(int id, ClienteUpdateRequest request);
    void eliminar(int id);
    ClienteResponse login(LoginRequest request);
    void activar(int id);

	
}
