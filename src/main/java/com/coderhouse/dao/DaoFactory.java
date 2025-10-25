package com.coderhouse.dao;

import org.springframework.stereotype.Service;

import com.coderhouse.entities.Especialidad;
import com.coderhouse.entities.Medico;
import com.coderhouse.entities.Paciente;
import com.coderhouse.entities.Turno;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Service
public class DaoFactory {

	@PersistenceContext
	private EntityManager em;
	
	@Transactional
	public void pacienteDao(Paciente paciente) {
		em.persist(paciente);
	}
	
	@Transactional
	public void medicoDao(Medico medico) {
		em.persist(medico);
	}
	
	@Transactional
	public void turnoDao(Turno turno) {
		em.persist(turno);
	}
	
	@Transactional
	public void especialidadDao(Especialidad especialidad) {
		em.persist(especialidad);
	}
	
	@Transactional
	public Paciente getPacienteById(Long pacienteId) throws Exception {
		try {
			
			String query = "SELECT p FROM Paciente p WHERE p.id = :id";
			
			TypedQuery<Paciente> queryTyped = em.createQuery(query, Paciente.class);
			
			return queryTyped.setParameter("id", pacienteId).getSingleResult();
			
		} catch (Exception err) {
			throw new Exception(err.getMessage());
		}
	}
	
	@Transactional
	public Medico getMedicoById(Long medicoId) throws Exception {
		try {
			
			String query = "SELECT m FROM Medico m WHERE m.id = :id";
			
			TypedQuery<Medico> queryTyped = em.createQuery(query, Medico.class);
			
			return queryTyped.setParameter("id", medicoId).getSingleResult();
			
		} catch (Exception err) {
			throw new Exception(err.getMessage());
		}
	}
	
	@Transactional
	public Turno getTurnoById(Long turnoId) throws Exception {
		try {
			
			String query = "SELECT t FROM Turno t WHERE t.id = :id";
			
			TypedQuery<Turno> queryTyped = em.createQuery(query, Turno.class);
			
			return queryTyped.setParameter("id", turnoId).getSingleResult();
			
		} catch (Exception err) {
			throw new Exception(err.getMessage());
		}
	}
	
	@Transactional
	public Especialidad getEspecialidadById(Long especialidadId) throws Exception{
		try {
			
			String query = "SELECT e FROM Especialidad e WHERE e.id = :id";
			
			TypedQuery<Especialidad> queryTyped = em.createQuery(query, Especialidad.class);
			
			return queryTyped.setParameter("id", especialidadId).getSingleResult();
			
		} catch (Exception err) {
			throw new Exception(err.getMessage());
		}
	}
	
	@Transactional
	public void asignarEspecialidadMedico(Long medicoId, Long especialidadId) throws Exception{
		
		Especialidad especialidad = getEspecialidadById(especialidadId);
		
		if(especialidad == null) {
			throw new Exception("La especialidad con ID " + especialidadId + " no existe");
		}
		
		Medico medico = getMedicoById(medicoId);
		
		if(medico == null) {
			throw new Exception("El medico con ID " + medicoId + " no existe");
		}
		
		medico.setEspecialidad(especialidad);
		
		em.merge(medico);
	}
	
	@Transactional
	public void asignarTurno(Long pacienteId, Long medicoId, Turno turno) throws Exception {
		try {
			
			Paciente paciente = getPacienteById(pacienteId);
			
			if(paciente == null) {
				throw new Exception("El paciente con ID " + pacienteId + " no existe");
			}
			
			Medico medico = getMedicoById(medicoId);
			
			if(medico == null) {
				throw new Exception("El medico con ID " + medicoId + " no existe");
			}
			
			turno.setPaciente(paciente);
			turno.setMedico(medico);
			
			em.persist(turno);
			
			medico.getTurnos().add(turno);
			paciente.getTurnos().add(turno);
			
			em.merge(medico);
			em.merge(paciente);
			
		} catch (Exception err) {
			throw new Exception(err.getMessage());
		}
		
	}
	
}
