package com.banco.cajero.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ClienteUpdateRequest {

	@NotBlank(message = "El nombre es obligatorio")
	@Size(min = 2, max = 50)
	private String nombre;
	
	@NotBlank(message = "El apellido es obligatorio")
	@Size(min = 2, max = 50)
	private String apellido;
	
	@Email(message = "Email no válido")
	private String email;
	
	private String telefono;
}
