package modelo;

import enums.Prioridad;

/**
 * Clase que representa una tarea urgente.
 * Hereda de la clase Tarea y agrega un deadline*/

public class TareaUrgente extends Tarea {
	
	private String deadline;
	
	/**
	 * Crea una nueva tarea urgente con un ID, descripción, prioridad y un deadline*/

	public TareaUrgente(int tarea_id, String descripcion, Prioridad prioridad, String deadline) {
		super(tarea_id, descripcion, prioridad);
		this.deadline = deadline;

	}
	
	/**
	 * Obtiene la fecha deadline de la tarea*/

	public String getDeadline() { return deadline; }
	
	/**
	 * Se modifica el deadline*/

	public void setDeadline(String deadline) { this.deadline = deadline; }
	
	/**
	 * Ejecuta la tarea urgente y muestra en la consola la descripción y su deadline*/

	@Override
	public void ejecutar() {
		System.out.println("[Urgente] Ejecutando tarea" +getDescripcion()+" | Deadline: "+deadline);

		
	}
	
	/**
	 * Obtiene un resumen de la información principal de la tarea urgente con descripcicón, deadline y estado*/

	@Override
	public String obtenerResumen() {

		return String.format("[Urgente] %s | Deadline: %s | Estado: %s", getDescripcion(), deadline, getEstado());
	}

}
