package enums;
/** 
 * Enum que representa el tipo de un usuario 
 * Un usuario puede ser Estudiante o trabajador*/

public enum TipoUsuario {
	ESTUDIANTE, TRABAJADOR;
	
	public static TipoUsuario desdeOpcion(int opcion) {
		return switch(opcion) {
		case 1 -> ESTUDIANTE;
		case 2 -> TRABAJADOR;
		default -> throw new IllegalArgumentException("Opción de usuario inválida");
		};
	}

}
