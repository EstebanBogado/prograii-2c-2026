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

	@BeforeEach
	void setUp() throws Exception {
		congresoTecnologico = new Congreso("Congreso de Tecnología");
		asistente1 = new Asistente("12345678", "Juan", "Pérez");
		asistenteRepetido = new Asistente("12345678", "Alberto", "Suárez");
		asistente3 = new Asistente("23456789", "Ana", "Gómez");
		asistente4 = new Asistente("11223344", "María", "González");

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
	void queAlCrearDosPersonasConMismoDNISeanLaMismaPersonaAunqueSusNombreDifieran() {

		asistente1.setAcreditacion(Acreditacion.GENERAL);
		asistenteRepetido.setAcreditacion(Acreditacion.AUSPICIANTE);
		congresoTecnologico.registrarAsistente(asistente1);
		congresoTecnologico.registrarAsistente(asistenteRepetido);

		assertEquals(Integer.valueOf(1), congresoTecnologico.getCantAsist());
	}

	@Test
	void elMontoQueAbonaUnAsistenteConCadaUnaDeLasTresAcreditaciones() {

		asistente1.setAcreditacion(Acreditacion.GENERAL);
		congresoTecnologico.registrarAsistente(asistente1);
		Actividad laboratorio = new Laboratorio("Hardening de servidores", 2, 8_000.0);
		Actividad taller1 = new Taller("Git desde cero", 2, 6_000.0);

		assertEquals(Double.valueOf(10_500.0), asistente1.getCostoEntrada(laboratorio));
		assertEquals(Double.valueOf(6_000.0), asistente1.getCostoEntrada(taller1));

		asistente1.setAcreditacion(Acreditacion.ALUMNO);
		assertEquals(Double.valueOf(3_000.0), asistente1.getCostoEntrada(taller1));

		asistente1.setAcreditacion(Acreditacion.AUSPICIANTE);
		assertEquals(Double.valueOf(0.0), asistente1.getCostoEntrada(taller1));
	}

	@Test
	void inscribirParticipantesYQueNoSePuedaExcederElCupoYQueNoInscribaDosPersonasIgualDNI() {
		congresoTecnologico.registrarAsistente(asistente1);
		congresoTecnologico.registrarAsistente(asistenteRepetido);
		congresoTecnologico.registrarAsistente(asistente3);
		congresoTecnologico.registrarAsistente(asistente4);

		Actividad laboratorio = new Laboratorio("Hardening de servidores", 2, 8_000.0);
		laboratorio.inscribirParticipante(asistente1);
		laboratorio.inscribirParticipante(asistenteRepetido);
		laboratorio.inscribirParticipante(asistente3);
		laboratorio.inscribirParticipante(asistente4);


		
		
		assertEquals(Integer.valueOf(2), laboratorio.getCantParticipantes());

		
		laboratorio.setCupoActividad(3);
		laboratorio.inscribirParticipante(asistente4);

		
		assertEquals(Integer.valueOf(3), laboratorio.getCantParticipantes());
	}

}
