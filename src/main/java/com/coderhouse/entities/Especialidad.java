package com.coderhouse.entities;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Especialidades")
public class Especialidad {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "Nombre", nullable = false, unique = true)
	private String nombre;
	
	@Column(name = "Descripcion", length = 255)
	private String descripcion;
	
    @OneToMany(mappedBy = "especialidad", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	private List<Medico> medicos;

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

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public List<Medico> getMedicos() {
		return medicos;
	}

	public void setMedicos(List<Medico> medicos) {
		this.medicos = medicos;
	}

	public Especialidad(Long id, String nombre, String descripcion, List<Medico> medicos) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.medicos = medicos;
	}

	public Especialidad() {
		super();
	}

	@Override
	public String toString() {
		return "Especialidad [id=" + id + ", nombre=" + nombre + ", descripcion=" + descripcion + ", medicos=" + medicos
				+ "]";
	}
}
