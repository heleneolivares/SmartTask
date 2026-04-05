package interfaces;

/**
 * Interfaz que define las acciones básicas que puede realizar una tarea dentro del sistema
 * Las tareas deben poder ejecutarse y entregar un resumen de su información
 * */
public interface Acciones {
	/** 
	 * Ejecuta la acción asociada a la tarea. */
	void ejecutar();
	
	/**
	 * Obtiene un resumen con la información de la tarea*/
	String obtenerResumen();

}
