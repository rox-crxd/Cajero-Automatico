package com.banco.cajero.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ClienteRequest {

	@NotBlank(message = "El DNI es obligatorio")
	@Size(min = 8, max = 8, message = "El DNI debe tener exactamente 8 dígitos")
	@Pattern(regexp = "\\d{8}", message = "El DNI solo debe contener números")
	private String dni;
	
	@NotBlank(message = "El nombre es obligatorio")
	@Size(min = 2, max = 50)
	private String nombre;
	
    @NotBlank(message = "El apellido es obligatorio")
    @Size(min = 2, max = 50)
    private String apellido;

    @Email(message = "Email no válido")
    private String email;

    private String telefono;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 6, message = "La contraseña debe tener mínimo 6 caracteres")
    private String password;
	
}
