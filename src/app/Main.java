package app;

import java.util.List;

/** 
 * Método principal que ejecuta la aplicación
 * Inicializa el gestor de tareas y muestra un menú en console
 * Permite crear usuarios, agregar tareas con 2 prioridades, eliminar tareas y marcar como completadas*/

import java.util.Scanner;

import enums.Prioridad;
import enums.TipoUsuario;
import modelo.Tarea;
import modelo.Usuario;
import servicio.GestorTareas;

public class Main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		GestorTareas gestor = new GestorTareas();
		int opcion = 0;
		
		// Menú 
		
		do {
			System.out.println("\n==== SMARTTASK ====");
			System.out.println("1. Crear Usuario");
			System.out.println("2. Listar Usuarios");
			System.out.println("3. Agregar tarea");
			System.out.println("4. Listar tareas");
			System.out.println("5. Marcar tarea como completada");
			System.out.println("6. Eliminar tarea");
			System.out.println("7. Salir");
			System.out.print("Seleccione una opción: ");
			
			if (!scanner.hasNextInt()) {
				System.out.println("Entrada inválida. Debe ingresar un número");
				scanner.nextLine();
				continue;
			}
			
			opcion = scanner.nextInt();
			scanner.nextLine();
			
			if (opcion < 1 || opcion > 7) {
				System.out.println("Por favor, ingrese una opción válida.");
				continue;
			} 
			
			// Conexión de las opciones del menú con el gestor de tareas
			switch (opcion) {
			case 1: 
				System.out.print("Ingrese nombre del usuario: ");
				String nombre = scanner.nextLine();
				
				System.out.println("Seleccione tipo de usuario: ");
				System.out.println("1. Estudiante");
				System.out.println("2. Trabajador");
				System.out.print("Opción: ");
				
				if (!scanner.hasNextInt()) {
					System.out.println("Entrada inválida. Debe ingresar un número");
					scanner.nextLine();
					break;
				}
				
				int opcionTipo = scanner.nextInt();
				scanner.nextLine();
				
				try {
					TipoUsuario tipo = TipoUsuario.desdeOpcion(opcionTipo);
					Usuario usuarioCreado = gestor.crearUsuario(nombre, tipo);
					
					System.out.println("Usuario creado correctamente:");
					System.out.println("ID: "+ usuarioCreado.getUsuario_id() + " | Nombre: " + usuarioCreado.getNombre() + " | Rol: " + usuarioCreado.obtenerRol());
				} catch (IllegalArgumentException e) {
					System.out.println("Error: " + e.getMessage());
				}
				break;
			
			case 2: 
				List<Usuario> usuarios = gestor.listarUsuarios();
				
				if (usuarios.isEmpty()) {
					System.out.println("No hay usuarios registrados");
				} else {
					System.out.println("\n-- Lista de usuarios --");
					for (Usuario u: usuarios) {
						System.out.println("ID: " +u.getUsuario_id() +" | Nombre: " +u.getNombre() + " | Rol: "+u.obtenerRol());
					}
				}
				break;
				
			case 3: 
				System.out.print("Ingrese ID del usuario");
				
				if(!scanner.hasNextInt()) {
					System.out.println("Entrada inválida. Debe ingresar un número.");
					scanner.nextLine();
					break;
				}
				int idUsuario = scanner.nextInt();
				scanner.nextLine();
				
				System.out.print("Ingrese descripción de la tarea: ");
				String descripcion = scanner.nextLine();
				
				System.out.println("Seleccione prioridad:");
				System.out.println("1. Normal");
				System.out.println("2. Urgente");
				System.out.print("Opción: ");
				
				if (!scanner.hasNextInt()) {
					System.out.println("Entrada inválida. Debe ingresar un número.");
					scanner.nextLine();
					break;
				}
				
				int opcionPrioridad = scanner.nextInt();
				scanner.nextLine();
				
				try {
					Prioridad prioridad = Prioridad.desdeOpcion(opcionPrioridad);
					
					if (prioridad == Prioridad.NORMAL) {
						Tarea tareaNormal = gestor.agregarTareaNormal(idUsuario, descripcion, prioridad);
						
						System.out.println("Tarea agregada correctamente: ");
						System.out.println("ID tarea: " + tareaNormal.getTarea_id());
						System.out.println(tareaNormal.obtenerResumen());
					} else if (prioridad == Prioridad.URGENTE) {
						System.out.print("Ingrese deadline: ");
						String deadline = scanner.nextLine();
						
						Tarea tareaUrgente = gestor.agregarTareaUrgente(idUsuario, descripcion, prioridad, deadline);
						
						System.out.println("Tarea agregada correctamente: ");
						System.out.println("ID tarea: " +tareaUrgente.getTarea_id());
						System.out.println(tareaUrgente.obtenerResumen());
					} 
					
				} catch (IllegalArgumentException e) {
					System.out.println("Error: " + e.getMessage());
				}
				break;
			
			case 4: 
				System.out.print("Ingrese ID del usuario: ");
				
				if(!scanner.hasNextInt()) {
					System.out.println("Entrada inválida. Debe ingresar un número.");
					scanner.nextLine();
					break;
				}
				int idUsuarioListar = scanner.nextInt();
				scanner.nextLine();
				
				try { 
					List<Tarea> tareas = gestor.listarTareas(idUsuarioListar);
					if (tareas.isEmpty()) {
						System.out.println("El usuario no tiene tareas registradas.");
					} else {
						System.out.println("\n-- Lista de tareas --");
						for (Tarea t : tareas ) {
							System.out.println("ID tarea: " + t.getTarea_id());
							System.out.println(t.obtenerResumen());
						}
					}
				} catch (IllegalArgumentException e) {
					System.out.println("Error: " + e.getMessage());
				}
				break;
				
			case 5: 
				System.out.print("Ingrese ID del usuario: ");
				if(!scanner.hasNextInt()) {
					System.out.println("Entrada inválida. Debe ingresar un número.");
					scanner.nextLine();
					break;
				}
				int idUsuarioCompletar = scanner.nextInt();
				
				System.out.print("Ingrese ID de la tarea: ");
				if(!scanner.hasNextInt()) {
					System.out.println("Entrada inválida. debe ingresar un número");
					scanner.nextLine();
					break;
				}
				int idTareaCompletar = scanner.nextInt();
				scanner.nextLine();
				
				try {
					boolean completada = gestor.marcarTareaComoCompletada(idUsuarioCompletar, idTareaCompletar);
					
					if (completada) {
						System.out.println("Tarea marcada como completada correctamente.");
					} else {
						System.out.println("No se encontró la tarea para ese usuario.");
					}
				} catch (IllegalArgumentException e) {
					System.out.println("Error: " +e.getMessage());
				}
				break;
				
			case 6: 
				System.out.print("Ingrese el ID del usuario: ");
				if(!scanner.hasNextInt()) {
					System.out.println("Entrada inválida. Debe ingresar un número.");
					scanner.nextLine();
					break;
				}
				int idUsuarioEliminarTarea = scanner.nextInt();
				
				System.out.print("Ingrese ID de la tarea: ");
				if(!scanner.hasNextInt()) {
					System.out.println("Entrada inválida. Debe ingresar un número.");
					scanner.nextLine();
					break;
				}
				int idTareaEliminar = scanner.nextInt();
				scanner.nextLine();
				try {
					boolean eliminada = gestor.eliminarTarea(idUsuarioEliminarTarea, idTareaEliminar);
					if(eliminada) {
						System.out.println("Tarea eliminada correctamente.");
					} else {
						System.out.println("No se encontró la tarea para este usuario.");
					}
				} catch (IllegalArgumentException e) {
					System.out.println("Error: " +e.getMessage());
				}
				break;

				
				
			case 7: 
				System.out.println("Programa cerrado");
				break;
			default: 
				System.out.println("Opción aún no completada.");
			}
		
		} while (opcion != 7);
		
		scanner.close();

	}

}
