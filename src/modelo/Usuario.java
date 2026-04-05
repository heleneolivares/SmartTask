package modelo;

import java.util.ArrayList;
import java.util.List;

import enums.TipoUsuario;

/**
 * Clase abstracta de un usuario dentro del sistema
 * Contiene la info de los usuarios, ID, nombre, tipo y la lista de tareas asignadas.*/

public abstract class Usuario {
	
	private final int usuario_id;
	private String nombre;
	private final TipoUsuario tipo;
	private final List<Tarea> tareas;
	
	/**
	 * Crea un nuevo usuario con un ID, nombre y tipo*/
	
	protected Usuario(int id, String nombre, TipoUsuario tipo) {
		this.usuario_id = id;
		this.nombre = nombre;
		this.tipo = tipo;
		this.tareas = new ArrayList<>();
	}
	
	/**
	 * Obtiene el id del usuario*/
	
	public int getUsuario_id() {	return usuario_id;	}
	
	/**
	 * Obtiene el nombre del usuario
	 */

	public String getNombre() {	return nombre;	}
	/**
	 * Se setea el nombre del usuario*/

	public void setNombre(String nombre) {	this.nombre = nombre;	}
	
	/**
	 * Se obtiene el tipo de usuario*/

	public TipoUsuario getTipo() {	return tipo;	}
	
	/**Se obtiene la lista de tareas de un usuario*/

	public List<Tarea> getTareas() {	return tareas;	}
	
	/**
	 * se obtiene la cantidad total de tareas de un usuario*/
	
	public int totalTareas() { return tareas.size(); }
	
	/** 
	 * Agrega una tarea a un usuario*/
	public void agregarTarea(Tarea t) {
		if(t != null) tareas.add(t);
	}
	
	/**
	 * Elimina una tarea según id del usuario*/
	public boolean eliminarTarea(int idTarea) {
		return tareas.removeIf(t -> t.getTarea_id() == idTarea);
		
	}
	/**
	 * Busca una tarea por su ID y devuelve la tarea encontrada o null si no existe*/
	public Tarea buscarTarea(int idTarea) {
		return tareas.stream()
				.filter(t -> t.getTarea_id() == idTarea)
				.findFirst()
				.orElse(null);
	}
	
	/**
	 * Obtiene el rol del usuario como string*/
	public abstract String obtenerRol();

}
