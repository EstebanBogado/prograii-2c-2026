package ar.edu.unlam.pbii.congreso;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Comparator;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ar.edu.unlam.pbii.actividad.Actividad;
import ar.edu.unlam.pbii.actividad.Charla;
import ar.edu.unlam.pbii.actividad.Disertacion;
import ar.edu.unlam.pbii.actividad.Laboratorio;
import ar.edu.unlam.pbii.actividad.Taller;
import ar.edu.unlam.pbii.excepciones.AsistenteNoRegistradoException;
import ar.edu.unlam.pbii.excepciones.AsistenteRepetidoException;
import ar.edu.unlam.pbii.excepciones.CupoCompletoException;

class CongresoTest {
	Congreso congresoTecnologico;
	Asistente asistente1;
	Asistente asistenteRepetido;
	Asistente asistente3;
	Asistente asistente4;
	Asistente asistente5;
	Asistente asistente6;

	@BeforeEach
	void setUp() throws Exception {
		congresoTecnologico = new Congreso("Congreso de Tecnología");
		asistente1 = new Asistente("12345678", "Juan", "Perez");
		asistenteRepetido = new Asistente("12345678", "Alberto", "Suarez");
		asistente3 = new Asistente("23456789", "Ana", "Perez");
		asistente4 = new Asistente("11223344", "Maria", "Gonzalez");
		asistente5 = new Asistente("22334455", "Laura", "Gimenez");
		asistente6 = new Asistente("33445566", "Roberto", "Pereyra");

	}

	@Test
	void elArancelDeCadaActividadIncluidosTalleresConDistintosArancelesBase() {
		Actividad charla = new Charla("Seguridad en la nube", 3, 0.0);
		Actividad taller1 = new Taller("Git desde cero", 2, 6_000.0);
		Actividad taller2 = new Taller("Fundamentos de la IA", 4, 10_000.0);
		Actividad laboratorio = new Laboratorio("Hardening de servidores", 2, 8_000.0);

		assertEquals(Double.valueOf(0.0), charla.getArancel());
		assertEquals(Double.valueOf(6_000.0), taller1.getArancel());
		assertEquals(Double.valueOf(10_000.0), taller2.getArancel());
		assertEquals(Double.valueOf(10_500.0), laboratorio.getArancel());

	}

	@Test
	void queAlCrearDosPersonasConMismoDNISeanLaMismaPersonaAunqueSusNombreDifieran() throws AsistenteRepetidoException {

		asistenteRepetido.setAcreditacion(Acreditacion.AUSPICIANTE);
		congresoTecnologico.registrarAsistente(asistente1);

		assertEquals(Integer.valueOf(1), congresoTecnologico.getCantAsist());
		assertThrows(AsistenteRepetidoException.class, () -> congresoTecnologico.registrarAsistente(asistenteRepetido));

	}

	@Test
	void elMontoQueAbonaUnAsistenteConCadaUnaDeLasTresAcreditaciones() throws AsistenteRepetidoException {

		congresoTecnologico.registrarAsistente(asistente1);
		Actividad laboratorio = new Laboratorio("Hardening de servidores", 2, 8_000.0);
		Actividad taller1 = new Taller("Git desde cero", 2, 6_000.0);

		assertEquals(Double.valueOf(10_500.0), laboratorio.getCostoEntrada(asistente1.getAcreditacion()));
		assertEquals(Double.valueOf(6_000.0), taller1.getCostoEntrada(asistente1.getAcreditacion()));

		asistente1.setAcreditacion(Acreditacion.ALUMNO);
		assertEquals(Double.valueOf(3_000.0), taller1.getCostoEntrada(asistente1.getAcreditacion()));

		asistente1.setAcreditacion(Acreditacion.AUSPICIANTE);
		assertEquals(Double.valueOf(0.0), taller1.getCostoEntrada(asistente1.getAcreditacion()));

	}

	@Test
	void inscribirParticipantesYQueNoSePuedaExcederElCupoYQueNoInscribaDosPersonasIgualDNI()
			throws AsistenteRepetidoException, CupoCompletoException, AsistenteNoRegistradoException {
		congresoTecnologico.registrarAsistente(asistente1);
		congresoTecnologico.registrarAsistente(asistente3);
		congresoTecnologico.registrarAsistente(asistente4);

		Actividad laboratorio = new Laboratorio("Hardening de servidores", 2, 8_000.0);

		congresoTecnologico.inscribirEnActividad(asistente1, laboratorio);
		congresoTecnologico.inscribirEnActividad(asistente4, laboratorio);

		assertEquals(Integer.valueOf(2), laboratorio.getCantParticipantes());

		assertThrows(CupoCompletoException.class,
				() -> congresoTecnologico.inscribirEnActividad(asistente3, laboratorio));

		laboratorio.setCupoActividad(4); /*
											 * al ampliar el cupo, automáticamente saca el primer elemento de la lista
											 * de espera y lo registra, así hasta tanto se vacíe la lista de espera o se
											 * agote el cupo
											 */

		assertEquals(Integer.valueOf(3), laboratorio.getCantParticipantes());

		assertThrows(AsistenteRepetidoException.class, () -> congresoTecnologico.registrarAsistente(asistenteRepetido));

		assertThrows(AsistenteNoRegistradoException.class,
				() -> congresoTecnologico.inscribirEnActividad(asistente5, laboratorio));

	}

	@Test
	void unAsistenteYaInscriptoCuandoElCupoEstáCompletoNoSeAgrega()
			throws AsistenteRepetidoException, CupoCompletoException, AsistenteNoRegistradoException {
		congresoTecnologico.registrarAsistente(asistente1);
		congresoTecnologico.registrarAsistente(asistente3);
		congresoTecnologico.registrarAsistente(asistente4);

		Actividad taller = new Taller("Git desde cero", 2, 6_000.0);

		congresoTecnologico.inscribirEnActividad(asistente1, taller);
		congresoTecnologico.inscribirEnActividad(asistente3, taller);

		assertEquals(Integer.valueOf(2), taller.getCantParticipantes());

		assertEquals(Integer.valueOf(2), taller.getCantParticipantes());
		assertThrows(AsistenteRepetidoException.class, () -> congresoTecnologico.registrarAsistente(asistenteRepetido));
		assertThrows(CupoCompletoException.class, () -> congresoTecnologico.inscribirEnActividad(asistente4, taller));

	}

	@Test
	void unAsistenteInscriptoQueCambiaDeAcreditaciónCambiaLoQueAbonaNoSeDuplicayNoDejaDeEstarInscripto()
			throws AsistenteRepetidoException, CupoCompletoException, AsistenteNoRegistradoException {
		congresoTecnologico.registrarAsistente(asistente1);
		congresoTecnologico.registrarAsistente(asistente3);
		congresoTecnologico.registrarAsistente(asistente4);

		assertThrows(AsistenteRepetidoException.class, () -> congresoTecnologico.registrarAsistente(asistenteRepetido));

		asistente3.setAcreditacion(Acreditacion.ALUMNO);
		asistente4.setAcreditacion(Acreditacion.ALUMNO);

		Actividad taller = new Taller("Git desde cero", 3, 6_000.0);
		Actividad laboratorio = new Laboratorio("Hardening de servidores", 2, 8_000.0);
		Actividad charla = new Charla("Seguridad en la nube", 6, 0.0);

		congresoTecnologico.inscribirEnActividad(asistente1, taller);
		congresoTecnologico.inscribirEnActividad(asistente3, taller);

		assertEquals(Double.valueOf(9_000.0), taller.getRacaudaciónActividad());

		congresoTecnologico.inscribirEnActividad(asistente4, taller);

		assertEquals(Double.valueOf(12_000.0), taller.getRacaudaciónActividad());
		assertThrows(AsistenteRepetidoException.class,
				() -> congresoTecnologico.inscribirEnActividad(asistenteRepetido, taller));

		congresoTecnologico.inscribirEnActividad(asistente1, laboratorio);
		congresoTecnologico.inscribirEnActividad(asistente4, laboratorio);

		assertEquals(Double.valueOf(15_750.0), laboratorio.getRacaudaciónActividad());
		assertEquals(Integer.valueOf(2), laboratorio.getCantParticipantes());

		congresoTecnologico.inscribirEnActividad(asistente1, charla);
		congresoTecnologico.inscribirEnActividad(asistente3, charla);
		congresoTecnologico.inscribirEnActividad(asistente4, charla);

		assertEquals(Double.valueOf(0.0), charla.getRacaudaciónActividad());
		assertThrows(AsistenteRepetidoException.class,
				() -> congresoTecnologico.inscribirEnActividad(asistenteRepetido, charla));
		assertEquals(Integer.valueOf(3), charla.getCantParticipantes());

	}

	@Test
	void alCargarUnAsistenteRepetidoArrojaAsistenteRepetidoException() throws Exception, AsistenteRepetidoException {

		asistenteRepetido.setAcreditacion(Acreditacion.AUSPICIANTE);
		congresoTecnologico.registrarAsistente(asistente1);

		assertThrows(AsistenteRepetidoException.class, () -> congresoTecnologico.registrarAsistente(asistenteRepetido));

	}

	@Test
	void alInscribirEnUnaActividadUnAsistenteRepetidoArrojaAsistenteRepetidoException()
			throws Exception, AsistenteRepetidoException {
		asistenteRepetido.setAcreditacion(Acreditacion.AUSPICIANTE);
		congresoTecnologico.registrarAsistente(asistente1);

		Actividad laboratorio = new Laboratorio("Hardening de servidores", 2, 8_000.0);

		congresoTecnologico.inscribirEnActividad(asistente1, laboratorio);

		assertThrows(AsistenteRepetidoException.class, () -> congresoTecnologico.registrarAsistente(asistenteRepetido));
		assertThrows(AsistenteRepetidoException.class,
				() -> congresoTecnologico.inscribirEnActividad(asistenteRepetido, laboratorio));

	}

	@Test
	void queNoSePuedaCrearTallerConArancelNuloONegativo() {
		assertThrows(IllegalArgumentException.class, () -> new Taller("Git desde cero", 2, null));
		assertThrows(IllegalArgumentException.class, () -> new Taller("Git desde cero", 2, -1.0));
	}

	@Test
	void queNoSePuedaCrearLaboratorioConArancelNuloONegativo() {
		assertThrows(IllegalArgumentException.class, () -> new Laboratorio("Git desde cero", 2, null));
		assertThrows(IllegalArgumentException.class, () -> new Laboratorio("Git desde cero", 2, -1.0));
	}

	@Test
	void validarQueAlCargarUnDNINullArrojeIllegalArgumentException() {
		assertThrows(IllegalArgumentException.class, () -> new Asistente("", "Juan", "Gómez"));
		assertThrows(IllegalArgumentException.class, () -> new Asistente(null, "Juan", "Gómez"));

	}

	@Test
	void eiminarUnAsistenteAUnEventoYQueSeActualiceLaCantidadDeParticipantes()
			throws AsistenteRepetidoException, CupoCompletoException, AsistenteNoRegistradoException {
		Actividad charla = new Charla("Seguridad en la nube", 3, 0.0);

		congresoTecnologico.registrarAsistente(asistente1);
		congresoTecnologico.registrarAsistente(asistente3);
		congresoTecnologico.registrarAsistente(asistente4);

		asistente3.setAcreditacion(Acreditacion.ALUMNO);
		asistente4.setAcreditacion(Acreditacion.ALUMNO);

		congresoTecnologico.inscribirEnActividad(asistente1, charla);
		congresoTecnologico.inscribirEnActividad(asistente3, charla);
		congresoTecnologico.inscribirEnActividad(asistente4, charla);

		assertEquals(Integer.valueOf(3), charla.getCantParticipantes());
		congresoTecnologico.borrarParticipante(asistente1, charla);
		assertEquals(Integer.valueOf(2), charla.getCantParticipantes());

	}

	@Test
	void alQuererEliminarUnAsistenteNoRegistradoArrojeAsistenteNoRegistradoExceptionYQueNoSeModifiqueLaColeccion()
			throws AsistenteRepetidoException, CupoCompletoException, AsistenteNoRegistradoException {
		Actividad charla = new Charla("Seguridad en la nube", 3, 0.0);

		congresoTecnologico.registrarAsistente(asistente1);
		congresoTecnologico.registrarAsistente(asistente3);
		congresoTecnologico.registrarAsistente(asistente4);

		asistente3.setAcreditacion(Acreditacion.ALUMNO);
		asistente4.setAcreditacion(Acreditacion.ALUMNO);

		congresoTecnologico.inscribirEnActividad(asistente1, charla);
		congresoTecnologico.inscribirEnActividad(asistente3, charla);
		congresoTecnologico.inscribirEnActividad(asistente4, charla);

		assertEquals(Integer.valueOf(3), charla.getCantParticipantes());
		assertThrows(AsistenteNoRegistradoException.class,
				() -> congresoTecnologico.borrarParticipante(asistente5, charla));
		assertEquals(Integer.valueOf(3), charla.getCantParticipantes());

	}

	@Test
	public void queLosParticipantesSeOrdenenPorApellidoYNombre() throws Exception {

		congresoTecnologico.registrarAsistente(asistente1);
		congresoTecnologico.registrarAsistente(asistente3);
		congresoTecnologico.registrarAsistente(asistente4);
		Actividad actividad = new Taller("Java avanzado", 10, 1000.0);

		congresoTecnologico.inscribirEnActividad(asistente1, actividad);/* Pérez */
		congresoTecnologico.inscribirEnActividad(asistente3, actividad);/* Gómez */
		congresoTecnologico.inscribirEnActividad(asistente4, actividad);/* González */

		List<Asistente> ordenados = actividad.getParticipantesOrdenados(
				Comparator.comparing(Asistente::getApellidoAsistente, String.CASE_INSENSITIVE_ORDER)
						.thenComparing(Asistente::getNombreAsistente, String.CASE_INSENSITIVE_ORDER));

		assertEquals("Gonzalez", ordenados.get(0).getApellidoAsistente());
		assertEquals("Perez", ordenados.get(1).getApellidoAsistente());
		assertEquals("Perez", ordenados.get(2).getApellidoAsistente());
	}

	@Test
	public void queLosAsistentesAlCongresoSeOrdenenPorApellidoYNombre() throws Exception {

		congresoTecnologico.registrarAsistente(asistente1);
		congresoTecnologico.registrarAsistente(asistente3);
		congresoTecnologico.registrarAsistente(asistente4);
		Actividad actividad = new Taller("Java avanzado", 10, 1000.0);

		congresoTecnologico.inscribirEnActividad(asistente1, actividad);/* Pérez */
		congresoTecnologico.inscribirEnActividad(asistente3, actividad);/* Gómez */
		congresoTecnologico.inscribirEnActividad(asistente4, actividad);/* González */

		List<Asistente> ordenados = congresoTecnologico.getParticipantesOrdenados(// usá la subclase que tengas
				Comparator.comparing(Asistente::getApellidoAsistente, String.CASE_INSENSITIVE_ORDER)
						.thenComparing(Asistente::getNombreAsistente, String.CASE_INSENSITIVE_ORDER));

		assertEquals("Maria", ordenados.get(0).getNombreAsistente());
		assertEquals("Ana", ordenados.get(1).getNombreAsistente());
		assertEquals("Juan", ordenados.get(2).getNombreAsistente());
	}

	@Test
	public void crearUnaNuevaActividadYUnaNuevaAcreditaciónYQueCalculeElValorDeLaEntrada()
			throws AsistenteRepetidoException, CupoCompletoException, AsistenteNoRegistradoException {
		Asistente disertante;

		congresoTecnologico.registrarAsistente(disertante = new Asistente("88552233", "Mario", "Pergolini"));
		disertante.setAcreditacion(Acreditacion.DISERTANTE);

		Actividad actividad = new Disertacion("Java avanzado", 10, 10000.0);

		congresoTecnologico.inscribirEnActividad(disertante, actividad);

		assertEquals(Integer.valueOf(1), actividad.getCantParticipantes());
		assertEquals(Double.valueOf(11_250.0), actividad.getCostoEntrada(disertante.getAcreditacion()));
	}

	@Test
	public void siElCupoEstaCompletoQueElParticipanteQuedeEnListaDeEspera()
			throws AsistenteRepetidoException, CupoCompletoException, AsistenteNoRegistradoException {
		congresoTecnologico.registrarAsistente(asistente1);
		congresoTecnologico.registrarAsistente(asistente3);
		congresoTecnologico.registrarAsistente(asistente4);
		congresoTecnologico.registrarAsistente(asistente5);

		Actividad actividad = new Taller("Java avanzado", 3, 1000.0);

		congresoTecnologico.inscribirEnActividad(asistente1, actividad);
		congresoTecnologico.inscribirEnActividad(asistente3, actividad);
		congresoTecnologico.inscribirEnActividad(asistente4, actividad);

		assertThrows(CupoCompletoException.class,
				() -> congresoTecnologico.inscribirEnActividad(asistente5, actividad));
		assertEquals(Integer.valueOf(1), actividad.getCantListaDeEspera());
	}

	@Test
	public void siSeGeneraUnaVacanteQueSaqueAlPrimeroDeLaListaDeEsperaYLoRegistreEnLaActividad()
			throws AsistenteRepetidoException, CupoCompletoException, AsistenteNoRegistradoException {
		congresoTecnologico.registrarAsistente(asistente1);
		congresoTecnologico.registrarAsistente(asistente3);
		congresoTecnologico.registrarAsistente(asistente4);
		congresoTecnologico.registrarAsistente(asistente5);
		congresoTecnologico.registrarAsistente(asistente6);

		Actividad actividad = new Taller("Java avanzado", 3, 1000.0);

		congresoTecnologico.inscribirEnActividad(asistente1, actividad);
		congresoTecnologico.inscribirEnActividad(asistente3, actividad);
		congresoTecnologico.inscribirEnActividad(asistente4, actividad);

		assertThrows(CupoCompletoException.class,
				() -> congresoTecnologico.inscribirEnActividad(asistente6, actividad));
		assertThrows(CupoCompletoException.class,
				() -> congresoTecnologico.inscribirEnActividad(asistente5, actividad));

		assertEquals(Integer.valueOf(2), actividad.getCantListaDeEspera());

		actividad.setCupoActividad(5);
		assertEquals(Integer.valueOf(0), actividad.getCantListaDeEspera());

	}
}
