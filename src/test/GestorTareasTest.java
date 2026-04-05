package test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import enums.Prioridad;
import enums.TipoUsuario;
import modelo.Tarea;
import modelo.Usuario;
import servicio.GestorTareas;

public class GestorTareasTest {

	private GestorTareas gestor;

	@BeforeEach
	void setUp() {
		gestor = new GestorTareas();
	}

	@Test
	void testCrearUsuario() {
		Usuario usuario = gestor.crearUsuario("Helene", TipoUsuario.ESTUDIANTE);

		assertNotNull(usuario);
		assertEquals(1, usuario.getUsuario_id());
		assertEquals("Helene", usuario.getNombre());
		assertEquals(TipoUsuario.ESTUDIANTE, usuario.getTipo());
		assertEquals(1, gestor.listarUsuarios().size());
	}

	@Test
	void testCrearUsuarioNombreVacioLanzaExcepcion() {
		assertThrows(IllegalArgumentException.class, () -> {
			gestor.crearUsuario("", TipoUsuario.ESTUDIANTE);
		});
	}

	@Test
	void testListarUsuarios() {
		gestor.crearUsuario("Helene", TipoUsuario.ESTUDIANTE);
		gestor.crearUsuario("Vanesa", TipoUsuario.TRABAJADOR);

		List<Usuario> usuarios = gestor.listarUsuarios();

		assertEquals(2, usuarios.size());
	}

	@Test
	void testFiltrarUsuariosPorTipo() {
		gestor.crearUsuario("Helene", TipoUsuario.ESTUDIANTE);
		gestor.crearUsuario("Vanesa", TipoUsuario.TRABAJADOR);
		gestor.crearUsuario("Ana", TipoUsuario.ESTUDIANTE);

		List<Usuario> estudiantes = gestor.filtrarUsuariosPorTipo(TipoUsuario.ESTUDIANTE);
		List<Usuario> trabajadores = gestor.filtrarUsuariosPorTipo(TipoUsuario.TRABAJADOR);

		assertEquals(2, estudiantes.size());
		assertEquals(1, trabajadores.size());
	}

	@Test
	void testBuscarUsuarioExistente() {
		gestor.crearUsuario("Helene", TipoUsuario.ESTUDIANTE);

		Optional<Usuario> usuario = gestor.buscarUsuario(1);

		assertTrue(usuario.isPresent());
		assertEquals("Helene", usuario.get().getNombre());
	}

	@Test
	void testBuscarUsuarioNoExistente() {
		Optional<Usuario> usuario = gestor.buscarUsuario(99);

		assertFalse(usuario.isPresent());
	}

	@Test
	void testAgregarTareaNormal() {
		gestor.crearUsuario("Helene", TipoUsuario.ESTUDIANTE);

		Tarea tarea = gestor.agregarTareaNormal(1, "Estudiar Java", Prioridad.NORMAL);

		assertNotNull(tarea);
		assertEquals(1, tarea.getTarea_id());
		assertEquals("Estudiar Java", tarea.getDescripcion());
		assertEquals(Prioridad.NORMAL, tarea.getPrioridad());
		assertEquals(1, gestor.listarTareas(1).size());
	}

	@Test
	void testAgregarTareaUrgente() {
		gestor.crearUsuario("Helene", TipoUsuario.ESTUDIANTE);

		Tarea tarea = gestor.agregarTareaUrgente(1, "Entregar proyecto", Prioridad.URGENTE, "10/04/2026");

		assertNotNull(tarea);
		assertEquals(1, tarea.getTarea_id());
		assertEquals("Entregar proyecto", tarea.getDescripcion());
		assertEquals(Prioridad.URGENTE, tarea.getPrioridad());
		assertEquals(1, gestor.listarTareas(1).size());
		assertTrue(tarea.obtenerResumen().contains("Deadline"));
	}

	@Test
	void testAgregarTareaConUsuarioNoExistenteLanzaExcepcion() {
		assertThrows(IllegalArgumentException.class, () -> {
			gestor.agregarTareaNormal(99, "Estudiar", Prioridad.NORMAL);
		});
	}

	@Test
	void testListarTareas() {
		gestor.crearUsuario("Helene", TipoUsuario.ESTUDIANTE);
		gestor.agregarTareaNormal(1, "Estudiar Java", Prioridad.NORMAL);
		gestor.agregarTareaUrgente(1, "Entregar proyecto", Prioridad.URGENTE, "10/04/2026");

		List<Tarea> tareas = gestor.listarTareas(1);

		assertEquals(2, tareas.size());
	}

	@Test
	void testMarcarTareaComoCompletada() {
		gestor.crearUsuario("Helene", TipoUsuario.ESTUDIANTE);
		gestor.agregarTareaNormal(1, "Estudiar Java", Prioridad.NORMAL);

		boolean resultado = gestor.marcarTareaComoCompletada(1, 1);

		assertTrue(resultado);
		assertTrue(gestor.listarTareas(1).get(0).estaCompletada());
	}

	@Test
	void testMarcarTareaNoExistenteRetornaFalse() {
		gestor.crearUsuario("Helene", TipoUsuario.ESTUDIANTE);

		boolean resultado = gestor.marcarTareaComoCompletada(1, 99);

		assertFalse(resultado);
	}

	@Test
	void testMarcarTareaConUsuarioNoExistenteLanzaExcepcion() {
		assertThrows(IllegalArgumentException.class, () -> {
			gestor.marcarTareaComoCompletada(99, 1);
		});
	}

	@Test
	void testEliminarTarea() {
		gestor.crearUsuario("Helene", TipoUsuario.ESTUDIANTE);
		gestor.agregarTareaNormal(1, "Estudiar Java", Prioridad.NORMAL);

		boolean resultado = gestor.eliminarTarea(1, 1);

		assertTrue(resultado);
		assertEquals(0, gestor.listarTareas(1).size());
	}

	@Test
	void testEliminarTareaNoExistenteRetornaFalse() {
		gestor.crearUsuario("Helene", TipoUsuario.ESTUDIANTE);

		boolean resultado = gestor.eliminarTarea(1, 99);

		assertFalse(resultado);
	}

	@Test
	void testEliminarTareaConUsuarioNoExistenteLanzaExcepcion() {
		assertThrows(IllegalArgumentException.class, () -> {
			gestor.eliminarTarea(99, 1);
		});
	}
}