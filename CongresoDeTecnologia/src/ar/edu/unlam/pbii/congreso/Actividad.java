package ar.edu.unlam.pbii.congreso;

import java.util.HashMap;
import java.util.Map;

public abstract class Actividad {

	protected String nombreActividad;
	protected Integer cupoActividad;
	protected Double valorBase;
	protected Double recaudacionActividad = 0.0;
	private Map<String, Asistente> participantes = new HashMap<>();

	public Actividad(String nombreActividad, Integer cupoActividad, Double valorBase) {
		validarNombre(nombreActividad);
		validarCupo(cupoActividad);
		validarValorBase(valorBase);
		this.nombreActividad = nombreActividad;
		this.cupoActividad = cupoActividad;
		this.valorBase = valorBase;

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
		if (this.participantes.containsKey(asistente.getDni())) {
			throw new AsistenteRepetidoException("Este evento está completo");
		}
		if (this.participantes.size() >= getCupoActividad()) {
			throw new CupoCompletoException("El evento está completo");
		}

		this.participantes.put(asistente.getDni(), asistente);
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

	public Double getRacaudaciónActividad() {
		Double total = 0.0;
		for (Asistente a : participantes.values())
			total += getCostoEntrada(a.getAcreditacion());
		return total;
	}

	protected void eliminarParticipante(Asistente asistente) throws AsistenteNoRegistradoException {
		if (!participantes.containsKey(asistente.getDni()))
			throw new AsistenteNoRegistradoException("La persona no está registrada, no se borró ningún registro");
		participantes.remove(asistente.getDni());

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

	private void validarValorBase(Double valorBase) {
		if (valorBase == null || valorBase < 0) {
			throw new IllegalArgumentException("El valor base debe ser un número mayor o igaul a cero");
		}
	}

	public abstract Double getCostoEntrada(Acreditacion acreditacion);

	public abstract Double getArancel();

}
