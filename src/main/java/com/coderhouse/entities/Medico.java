package com.coderhouse.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Medicos")
public class Medico {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "Nombre", nullable = false)
	private String nombre;

	@Column(name = "Apellido", nullable = false)
	private String apellido;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "especialidad_id", nullable = false)
	private Especialidad especialidad;
	
	@Column(name = "Matricula", nullable = false, unique = true)
	private String matricula;

	@Column(name = "Email", unique = true)
	private String email;
	
	@Column(name = "Telefono", unique = true)
	private String telefono;

	@OneToMany(mappedBy = "medico", fetch = FetchType.EAGER)
	private List<Turno> turnos = new ArrayList<>();
	
	public Medico(Long id, String nombre, Especialidad especialidad, String matricula, String email, String telefono) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.especialidad = especialidad;
		this.matricula = matricula;
		this.email = email;
		this.telefono = telefono;
	}

	public Medico(String nombre, String apellido, Especialidad especialidad, String matricula) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.especialidad = especialidad;
		this.matricula = matricula;
	}

	public Medico() {
		super();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public Especialidad getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(Especialidad especialidad) {
		this.especialidad = especialidad;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public List<Turno> getTurnos() {
		return turnos;
	}

	public void setTurnos(List<Turno> turnos) {
		this.turnos = turnos;
	}

	@Override
	public String toString() {
		return "Medico [id=" + id + ", nombre=" + nombre 
				+ ", especialidad=" + especialidad + ", matricula=" + matricula
				+ ", email=" + email + ", telefono=" + telefono + "]";
	}
}
