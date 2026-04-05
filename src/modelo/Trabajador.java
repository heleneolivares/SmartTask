package modelo;

import enums.TipoUsuario;

/**
 * Clase que representa a un usuario de tipo trabajador que hereda de la clase Usuario y define el rol como trabajador*/
public class Trabajador  extends Usuario{

	/**
	 * Crea un nuevo trabajador con su ID y nombre*/
	public Trabajador(int id, String nombre) {
		super(id, nombre, TipoUsuario.TRABAJADOR);		// TODO Auto-generated constructor stub
	}
	/**
	 * Obtiene el rol del usuario como texto*/
	@Override
	public String obtenerRol() {
		return "Empleado / Funcionario";
	}

}
