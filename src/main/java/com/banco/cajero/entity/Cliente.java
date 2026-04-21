package com.banco.cajero.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // se mapeará a una tabla en la base de datos
@Table(name = "clientes") 
@Data // Genera automáticamente getters, setters, toString, equals y hashCode
@NoArgsConstructor // Genera un constructor vacío (sin parámetros)
@AllArgsConstructor //Genera un constructor con todos los atributos como parámetros
@Builder // Permite crear objetos usando el patrón Builder (más limpio y legible)
public class Cliente {

	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(unique = true, nullable = false, length = 8)
	@NotBlank(message = "El DNI es obligatorio")
	@Size(min = 8, max = 8, message = "El DNI debe tener 8 dígitos")
	private String dni;

	@Column(nullable = false)
	@NotBlank(message = "El nombre es obligatorio")
	private String nombre;
	
	@Column(nullable = false)
	@NotBlank(message = "El apellido es obligatorio")
	private String apellido;
	
	@Email(message = "El email no es válido")
	private String email;
	
	private String telefono;
	
	@Column(nullable = false)
	private String password;
	
	@Column(name = "fecha_registro")
	private LocalDateTime fechaRegistro;
	
	private Boolean activo = true;
	
	@OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, fetch = FetchType.LAZY) // Relación de uno a muchos
	private List<Cuenta> cuenta;
	
	@PrePersist // Se ejecuta antes de guardar por primera vez en la BD
	public void prePersist() {
		this.fechaRegistro = LocalDateTime.now();
	}
}
