package ar.edu.unlam.pbii.congreso;

import java.util.HashSet;
import java.util.Set;

public abstract class Actividad {

	protected String nombreActividad;
	protected Integer cupoActividad;
	protected Double recaudacionActividad = 0.0;
	private Set<Asistente> participantes = new HashSet<Asistente>();

	public Actividad(String nombreActividad, Integer cupoActividad) {
		validarNombre(nombreActividad);
		validarCupo(cupoActividad);
		this.nombreActividad = nombreActividad;
		this.cupoActividad = cupoActividad;
	}

	public String getNombreAcividad() {

		return nombreActividad;
	}

	public Integer getCupoActividad() {

		return cupoActividad;
	}

	public void inscribirParticipante(Asistente asistente) throws AsistenteRepetidoException, CupoCompletoException {
		if (asistente == null) {
			throw new IllegalArgumentException("El asistente no puede ser nulo");
		}
		if (asistente.getAcreditacion() == null) {
			throw new IllegalArgumentException("El asistente no tiene acreditación asignada");
		}
		if (participantes.size() >= cupoActividad) {
			throw new CupoCompletoException("Este evento está completo");
		}
		for (Asistente a : participantes) {
			if (asistente.getDni().equals(a.getDni())) {
				throw new AsistenteRepetidoException("Este participante ya se encuentra inscripto");
			}
		}
		participantes.add(asistente);
		recaudacionActividad += getCostoEntrada(asistente.getAcreditacion());
	}

	public void setCupoActividad(Integer cupo) {
		validarCupo(cupo);
		if (cupo < participantes.size()) {
			throw new IllegalArgumentException(
					"El cupo no puede ser menor a la cantidad de inscriptos (" + participantes.size() + ")");
		}
		this.cupoActividad = cupo;
	}

	public Integer getCantParticipantes() {
		return this.participantes.size();
	}

	public abstract Double getCostoEntrada(Acreditacion acreditacion);

	public Double getRacaudaciónActividad() {
		return recaudacionActividad;
	}

	private static void validarNombre(String nombre) {
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre de la actividad no puede ser nulo ni vacío");
		}
	}

	private static void validarCupo(Integer cupo) {
		if (cupo == null || cupo <= 0) {
			throw new IllegalArgumentException("El cupo debe ser un número mayor a cero");
		}
	}

	public abstract Double getArancel();

	protected void eliminarParticipante(Asistente asistente) throws AsistenteNoRegistradoException {
		for (Asistente a : participantes) {
			if (!participantes.contains(a))
				throw new AsistenteNoRegistradoException("La persona no está registrada, no se borró ningún registro");
		
		}
		participantes.remove(asistente);
	}

}
