package servicio;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import enums.Prioridad;
import enums.TipoUsuario;
import modelo.Estudiante;
import modelo.Tarea;
import modelo.TareaNormal;
import modelo.TareaUrgente;
import modelo.Trabajador;
import modelo.Usuario;

public class GestorTareas {
	/**
	 * Clase encargada de gestionar los usuarios y las tareas del sistema
	 * Podemos crear usuarios, buscarlos, filtrarlos y administrar sus tareas. */
	
	private final List<Usuario> usuarios;
	private int contadorUsuarios;
	private int contadorTareas;
	/**
	 * Crea un nuevo gestor de tareas*/

	public GestorTareas() {
		this.usuarios = new ArrayList<>();
		this.contadorUsuarios = 0;
		this.contadorTareas = 0;
	}
	
	// Gestion de usuario.
	/**
	 * Crea un nuevo usuario con nombre y tipo y devuelve el usuario creado. 
	 * Hay control de error si ek nombre esta vacío*/
	
	public Usuario crearUsuario(String nombre, TipoUsuario tipo) {
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre no puede estar vacio");
		}
		int nuevoId = ++contadorUsuarios;
		Usuario usuario = switch (tipo) {
		case ESTUDIANTE -> new Estudiante(nuevoId, nombre);
		case TRABAJADOR -> new Trabajador(nuevoId, nombre);
		};
		usuarios.add(usuario);
		return usuario;
	}
	
	/**
	 * Obtiene la lista de usuarios registrados*/
	public List<Usuario> listarUsuarios() {
		return usuarios;
	}
	
	/**
	 * Filtra usuarios según su tipo*/
	public List<Usuario> filtrarUsuariosPorTipo(TipoUsuario tipo) {
		return usuarios.stream()
				.filter(u -> u.getTipo() == tipo)
				.collect(Collectors.toList());
	}
	
	/**
	 * Busca un usuario por su id*/
	public Optional<Usuario> buscarUsuario(int idUsuario) {
		return usuarios.stream().filter(u -> u.getUsuario_id() == idUsuario).findFirst();
	}
	
	// Gestion de Tareas
	
	/**
	 * Agrega una tarea de tipo normal a un usuario*/
	
	public Tarea agregarTareaNormal(int idUsuario, String descripcion, Prioridad prioridad) {
		Usuario u = buscarUsuario(idUsuario).orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
		Tarea t = new TareaNormal(++contadorTareas, descripcion, prioridad);
		
		u.agregarTarea(t);
		return t;
	}
	 /** Agrega una tarea de tipo urgente a un usuario*/
	public Tarea agregarTareaUrgente(int idUsuario, String descripcion, Prioridad prioridad, String deadline) {
		Usuario u = buscarUsuario(idUsuario).orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
		Tarea t = new TareaUrgente(++contadorTareas, descripcion, prioridad, deadline);
		
		u.agregarTarea(t);
		return t;
	}
	
	/**
	 * Obtiene la lista de tareas de un usuario*/
	public List<Tarea> listarTareas(int idUsuario) {
		Usuario u = buscarUsuario(idUsuario)
				.orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
		return u.getTareas();
	}
	
	/**Marca una tarea como completada.
	 * True si la tarea fue marcada como completada y false si la tarea no existe*/
	public boolean marcarTareaComoCompletada(int idUsuario, int idTarea) {
		Usuario u = buscarUsuario(idUsuario).orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
		Tarea t = u.buscarTarea(idTarea);
		if (t == null ) {
			return false;
		}
		t.marcarCompletada();
		return true;
	}
	/**
	 * Elimina una tarea de un usuario*/
	public boolean eliminarTarea(int idUsuario, int idTarea) {
		Usuario u = buscarUsuario(idUsuario)
				.orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));
		return u.eliminarTarea(idTarea);
		
	}
	
	
	
	
}
