package modelo;

import enums.Prioridad;

/**
 * Clase que representa una tarea de prioridad normal. 
 * Hereda de la clase Tarea y define el comportamiento de una tarea normal*/
public class TareaNormal extends Tarea{
	
	/**
	 * Crea una nueva tarea normal con id, descripción y prioridad*/

	public TareaNormal(int tarea_id, String descripcion, Prioridad prioridad) {
		super(tarea_id, descripcion, prioridad);
	}
	
	/**
	 * Ejecuta la tarea normal y muestra un mensaje en consola indicando que la tarea está siendo ejecutada. 
	 * Actualmente no esta siendo ocupada por el Main*/

	@Override
	public void ejecutar() {
		System.out.println("[Normal] Ejecutando tarea " +getDescripcion());
		
	}
/**
 * Obtiene un resumen de la información de la tarea normal*/
	@Override
	public String obtenerResumen() {
		return String.format("[NORMAL] %s | Prioridad: %s | Estado: %s", getDescripcion(), getPrioridad(), getEstado());
	}

}
