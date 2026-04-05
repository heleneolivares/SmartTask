package modelo;

import enums.TipoUsuario;

/**
 * Clase que representa a un usuario de tipo estudiante
 * Hereda de la clase Usuario y define el rol específico*/

public class Estudiante extends Usuario {

	/**
	 * Crea un nuevo estudiante con su id, nombre, y el rol*/
	
	public Estudiante(int id, String nombre) {
		super(id, nombre, TipoUsuario.ESTUDIANTE);
	}
	
	/**
	 * Obtiene el rol del usuario como string*/
	@Override
	public String obtenerRol() {
		return "Estudiante";
	}

}
