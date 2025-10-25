package com.coderhouse.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Turnos")
public class Turno {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "Fecha", nullable = false)
	private LocalDate fecha;
	
	@Column(name = "Observaciones")
    private String observaciones;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "paciente_id", nullable = false)
    private Paciente paciente;
    
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "medico_id", nullable = false)
    private Medico medico;

	public Turno(Long id, LocalDate fecha, String observaciones, Paciente paciente, Medico medico) {
		super();
		this.id = id;
		this.fecha = fecha;
		this.observaciones = observaciones;
		this.paciente = paciente;
		this.medico = medico;
	}

	public Turno(LocalDate fecha, Paciente paciente, Medico medico) {
		super();
		this.fecha = fecha;
		this.paciente = paciente;
		this.medico = medico;
	}

	public Turno() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public Paciente getPaciente() {
		return paciente;
	}

	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}

	public Medico getMedico() {
		return medico;
	}

	public void setMedico(Medico medico) {
		this.medico = medico;
	}

	@Override
	public String toString() {
		return "Turno [id=" + id + ", fecha=" + fecha 
				+ ", observaciones=" + observaciones + ", paciente=" + paciente
				+ ", medico=" + medico + "]";
	}
    
}
