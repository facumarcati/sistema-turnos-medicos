package com.coderhouse;

import java.time.LocalDate;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.coderhouse.dao.DaoFactory;
import com.coderhouse.entities.Especialidad;
import com.coderhouse.entities.Medico;
import com.coderhouse.entities.Paciente;
import com.coderhouse.entities.Turno;

@SpringBootApplication
public class SistemaTurnosMedicosApplication implements CommandLineRunner {

	@Autowired
	private DaoFactory dao;
	
	public static void main(String[] args) {
		SpringApplication.run(SistemaTurnosMedicosApplication.class, args);
	}
	
	@Override
	public void run(String... args) throws Exception{
		Scanner sc = new Scanner(System.in);

        boolean running = true;

        while (running) {
            try {
                System.out.println("\n=== SISTEMA DE TURNOS MÉDICOS ===");
                System.out.println("1 - Crear Especialidad");
                System.out.println("2 - Crear Médico");
                System.out.println("3 - Crear Paciente");
                System.out.println("4 - Crear y Asignar Turno");
                System.out.println("0 - Salir");
                System.out.print("Seleccione una opción: ");

                int opcion = Integer.parseInt(sc.nextLine());

                switch (opcion) {
                    case 1:
                    	System.out.print("Nombre especialidad: ");
                        String nombre = sc.nextLine();

                        Especialidad especialidad = new Especialidad();
                        especialidad.setNombre(nombre);

                        try {
                            dao.especialidadDao(especialidad);
                            System.out.println("Especialidad creada correctamente.");
                        } catch (Exception e) {
                            System.out.println("No se pudo crear la especialidad: " + e.getMessage());
                        }
                        break;

                    case 2:
                    	try {
                            System.out.print("Nombre médico: ");
                            String nombreMed = sc.nextLine();
                            
                            System.out.print("Apellido medico: ");
                            String apellidoMed = sc.nextLine();

                            System.out.print("Número matrícula: ");
                            String numMatricula = sc.nextLine();

                            System.out.print("ID especialidad: ");
                            Long espId = Long.parseLong(sc.nextLine());

                            Especialidad esp = dao.getEspecialidadById(espId);

                            Medico medico = new Medico(nombreMed, apellidoMed, esp, numMatricula);
                            dao.medicoDao(medico);

                            System.out.println("Médico creado correctamente.");
                        } catch (Exception e) {
                            System.out.println("No se puede crear el médico: " + e.getMessage());
                        }
                        break;

                    case 3:
                    	try {
                            System.out.print("Nombre paciente: ");
                            String nombrePaciente = sc.nextLine();

                            System.out.print("Apellido paciente: ");
                            String apellidoPaciente = sc.nextLine();

                            System.out.print("DNI paciente: ");
                            String dniPaciente = sc.nextLine();

                            Paciente paciente = new Paciente(nombrePaciente, apellidoPaciente, dniPaciente);

                            dao.pacienteDao(paciente);

                            System.out.println("Paciente creado correctamente: " + paciente);

                        } catch (Exception e) {
                            System.out.println("No se pudo crear el paciente: " + e.getMessage());
                        }
                    	break;

                    case 4:
                    	try {
                            System.out.print("ID paciente: ");
                            Long pacienteId = Long.parseLong(sc.nextLine());

                            System.out.print("ID médico: ");
                            Long medicoId = Long.parseLong(sc.nextLine());

                            System.out.print("Fecha del turno (YYYY-MM-DD): ");
                            String fechaStr = sc.nextLine();
                            LocalDate fecha = LocalDate.parse(fechaStr);

                            Turno turno = new Turno();
                            turno.setFecha(fecha);

                            dao.asignarTurno(pacienteId, medicoId, turno);

                            System.out.println("Turno asignado correctamente:");

                        } catch (Exception e) {
                            System.out.println("No se pudo asignar el turno: " + e.getMessage());
                        }
                        break;

                    case 0:
                        running = false;
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opción inválida. Intente nuevamente.");
                        break;
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
	}

}
