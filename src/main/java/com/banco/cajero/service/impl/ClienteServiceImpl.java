package com.banco.cajero.service.impl;

import com.banco.cajero.dto.request.ClienteRequest;
import com.banco.cajero.dto.request.ClienteUpdateRequest;
import com.banco.cajero.dto.request.LoginRequest;
import com.banco.cajero.dto.response.ClienteResponse;
import com.banco.cajero.dto.response.CuentaResponse;
import com.banco.cajero.entity.Cliente;
import com.banco.cajero.exception.ResourceNotFoundException;
import com.banco.cajero.repository.ClienteRepository;
import com.banco.cajero.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public ClienteResponse registrar(ClienteRequest request) {
        if (clienteRepository.existsByDni(request.getDni())) {
            throw new IllegalArgumentException("Ya existe un cliente con el DNI: " + request.getDni());
        }
        if (request.getEmail() != null && clienteRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Ya existe un cliente con ese email");
        }

        Cliente cliente = Cliente.builder()
                .dni(request.getDni())
                .nombre(request.getNombre())
                .apellido(request.getApellido())
                .email(request.getEmail())
                .telefono(request.getTelefono())
                .password(passwordEncoder.encode(request.getPassword()))
                .activo(true)
                .build();

        return mapToResponse(clienteRepository.save(cliente));
    }

    @Override
    public ClienteResponse login(LoginRequest request) {
        Cliente cliente = clienteRepository.findByDni(request.getDni())
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Cliente no encontrado con DNI: " + request.getDni()));

        if (!passwordEncoder.matches(request.getPassword(), cliente.getPassword())) {
            throw new IllegalArgumentException("Contraseña incorrecta");
        }
        if (!cliente.getActivo()) {
            throw new IllegalArgumentException("La cuenta del cliente está desactivada");
        }

        return mapToResponse(cliente);
    }

    @Override
    public ClienteResponse buscarPorDni(String dni) {
        return mapToResponse(clienteRepository.findByDni(dni)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con DNI: " + dni)));
    }

    @Override
    public ClienteResponse buscarPorId(int id) {
        return mapToResponse(clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + id)));
    }

    @Override
    public List<ClienteResponse> listarTodos() {
        return clienteRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ClienteResponse actualizar(int id, ClienteUpdateRequest request) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + id));

        cliente.setNombre(request.getNombre());
        cliente.setApellido(request.getApellido());
        cliente.setEmail(request.getEmail());
        cliente.setTelefono(request.getTelefono());

        return mapToResponse(clienteRepository.save(cliente));
    }

    @Override
    public void eliminar(int id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + id));
        cliente.setActivo(false);
        clienteRepository.save(cliente);
    }

    @Override
    public void activar(int id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + id));
        cliente.setActivo(true);
        clienteRepository.save(cliente);
    }

    private ClienteResponse mapToResponse(Cliente cliente) {
        List<CuentaResponse> cuentas = cliente.getCuenta() == null ? List.of() :
                cliente.getCuenta().stream()
                        .map(c -> CuentaResponse.builder()
                                .id(c.getId())
                                .numeroCuenta(c.getNumeroCuenta())
                                .tipoCuenta(c.getTipoCuenta().name())
                                .saldo(c.getSaldo())
                                .activa(c.getActiva())
                                .fechaApertura(c.getFechaApertura())
                                .nombreCliente(cliente.getNombre() + " " + cliente.getApellido())
                                .build())
                        .collect(Collectors.toList());

        return ClienteResponse.builder()
                .id(cliente.getId())
                .dni(cliente.getDni())
                .nombre(cliente.getNombre())
                .apellido(cliente.getApellido())
                .email(cliente.getEmail())
                .telefono(cliente.getTelefono())
                .activo(cliente.getActivo())
                .fechaRegistro(cliente.getFechaRegistro())
                .cuentas(cuentas)
                .build();
    }
}