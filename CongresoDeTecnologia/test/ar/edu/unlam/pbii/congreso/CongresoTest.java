package ar.edu.unlam.pbii.congreso;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CongresoTest {
	Congreso congresoTecnologico;
	Asistente asistente1;
	Asistente asistenteRepetido;
	Asistente asistente3;
	Asistente asistente4;
	Asistente asistente5;

	@BeforeEach
	void setUp() throws Exception {
		congresoTecnologico = new Congreso("Congreso de Tecnología");
		asistente1 = new Asistente("12345678", "Juan", "Pérez");
		asistenteRepetido = new Asistente("12345678", "Alberto", "Suárez");
		asistente3 = new Asistente("23456789", "Ana", "Gómez");
		asistente4 = new Asistente("11223344", "María", "González");
		asistente5 = new Asistente("22334455", "Laura", "Giménez");

	}

	@Test
	void elArancelDeCadaActividadIncluidosTalleresConDistintosArancelesBase() {
		Actividad charla = new Charla("Seguridad en la nube", 3);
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

		asistente1.setAcreditacion(Acreditacion.GENERAL);
		asistenteRepetido.setAcreditacion(Acreditacion.AUSPICIANTE);
		congresoTecnologico.registrarAsistente(asistente1);

		assertEquals(Integer.valueOf(1), congresoTecnologico.getCantAsist());
		assertThrows(AsistenteRepetidoException.class, () -> congresoTecnologico.registrarAsistente(asistenteRepetido));

	}

	@Test
	void elMontoQueAbonaUnAsistenteConCadaUnaDeLasTresAcreditaciones() throws AsistenteRepetidoException {

		asistente1.setAcreditacion(Acreditacion.GENERAL);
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

		laboratorio.setCupoActividad(3);

		congresoTecnologico.inscribirEnActividad(asistente3, laboratorio);

		assertEquals(Integer.valueOf(3), laboratorio.getCantParticipantes());
		assertThrows(CupoCompletoException.class,
				() -> congresoTecnologico.inscribirEnActividad(asistenteRepetido, laboratorio));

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

		asistente1.setAcreditacion(Acreditacion.GENERAL);
		asistente3.setAcreditacion(Acreditacion.ALUMNO);
		asistenteRepetido.setAcreditacion(Acreditacion.GENERAL);
		asistente4.setAcreditacion(Acreditacion.ALUMNO);

		Actividad taller = new Taller("Git desde cero", 3, 6_000.0);
		Actividad laboratorio = new Laboratorio("Hardening de servidores", 2, 8_000.0);
		Actividad charla = new Charla("Seguridad en la nube", 6);

		congresoTecnologico.inscribirEnActividad(asistente1, taller);
		congresoTecnologico.inscribirEnActividad(asistente3, taller);

		assertEquals(Double.valueOf(9_000.0), taller.getRacaudaciónActividad());

		congresoTecnologico.inscribirEnActividad(asistente4, taller);

		assertEquals(Double.valueOf(12_000.0), taller.getRacaudaciónActividad());
		assertThrows(CupoCompletoException.class,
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
		asistente1.setAcreditacion(Acreditacion.GENERAL);
		asistenteRepetido.setAcreditacion(Acreditacion.AUSPICIANTE);
		congresoTecnologico.registrarAsistente(asistente1);

		assertThrows(AsistenteRepetidoException.class, () -> congresoTecnologico.registrarAsistente(asistenteRepetido));

	}

	@Test
	void alInscribirEnUnaActividadUnAsistenteRepetidoArrojaAsistenteRepetidoException()
			throws Exception, AsistenteRepetidoException {
		asistente1.setAcreditacion(Acreditacion.GENERAL);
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
		Actividad charla = new Charla("Seguridad en la nube", 3);

		congresoTecnologico.registrarAsistente(asistente1);
		congresoTecnologico.registrarAsistente(asistente3);
		congresoTecnologico.registrarAsistente(asistente4);

		asistente1.setAcreditacion(Acreditacion.GENERAL);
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
		Actividad charla = new Charla("Seguridad en la nube", 3);

		congresoTecnologico.registrarAsistente(asistente1);
		congresoTecnologico.registrarAsistente(asistente3);
		congresoTecnologico.registrarAsistente(asistente4);

		asistente1.setAcreditacion(Acreditacion.GENERAL);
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
}
