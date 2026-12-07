package ar.edu.unlam.pbii.actividad;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

import ar.edu.unlam.pbii.congreso.Acreditacion;
import ar.edu.unlam.pbii.congreso.Asistente;
import ar.edu.unlam.pbii.excepciones.AsistenteNoRegistradoException;
import ar.edu.unlam.pbii.excepciones.AsistenteRepetidoException;
import ar.edu.unlam.pbii.excepciones.CupoCompletoException;

public abstract class Actividad {

	protected String nombreActividad;
	protected Integer cupoActividad;
	protected Double valorBase;
	protected Double recaudacionActividad = 0.0;
	private Map<String, Asistente> participantes = new HashMap<>();
	private Queue<Asistente> listaDeEspera = new ArrayDeque<Asistente>();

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

	/**
	 * Valida que los argumentos no sean null y que no se exceda el cupo de la
	 * actividad, inserta el participante en la colección
	 * 
	 * @param asistente
	 * @throws AsistenteRepetidoException
	 * @throws CupoCompletoException
	 * @throws AsistenteNoRegistradoException
	 */
	public void inscribirParticipante(Asistente asistente)
			throws AsistenteRepetidoException, CupoCompletoException, AsistenteNoRegistradoException {
		if (asistente == null) {
			throw new IllegalArgumentException("El asistente no puede ser nulo");
		}
		if (asistente.getAcreditacion() == null) {
			throw new IllegalArgumentException("El asistente no tiene acreditación asignada");
		}
		if (this.participantes.containsKey(asistente.getDni())) {
			throw new AsistenteRepetidoException("Asistente repedito");
		}
		if (this.participantes.size() >= getCupoActividad()) {
			agregarAListaDeEspera(asistente);
			throw new CupoCompletoException("El evento está completo");
		}
		this.participantes.put(asistente.getDni(), asistente);
	}

	/**
	 * Recibe un Integer y modifica la cantidprivate void validarValorBase(Double
	 * valorBase) { if (valorBase == null || valorBase < 0) { throw new
	 * IllegalArgumentException("El valor base debe ser un número mayor o igaul a
	 * cero"); } }ad de personas que pueden asistir a la actividad
	 * 
	 * @param cupo
	 */
	public void setCupoActividad(Integer cupo) {
		validarCupo(cupo);
		if (cupo < participantes.size()) {
			throw new IllegalArgumentException(
					"El cupo no puede ser menor a la cantidad de inscriptos (" + participantes.size() + ")");
		}
		this.cupoActividad = cupo;
		promoverDesdeListaDeEspera();
	}

	private void promoverDesdeListaDeEspera() {

		while (participantes.size() <= getCupoActividad() && !listaDeEspera.isEmpty()) {
			Asistente siguiente = listaDeEspera.poll();
			participantes.put(siguiente.getDni(), siguiente);
		}

	}

	/**
	 * retorna un Integer indicando la cantidad de asistentes a una actividad
	 * 
	 * @return
	 */
	public Integer getCantParticipantes() {
		return this.participantes.size();
	}

	public Double getRacaudaciónActividad() {
		Double total = 0.0;
		for (Asistente a : participantes.values())
			total += getCostoEntrada(a.getAcreditacion());
		return total;
	}

	/**
	 * Recorre la colección de participantes a la actividad y si lo encuentra lo
	 * elimina del listado
	 * 
	 * @param asistente
	 * @throws AsistenteNoRegistradoException
	 */
	public void eliminarParticipante(Asistente asistente) throws AsistenteNoRegistradoException {
		if (!participantes.containsKey(asistente.getDni()))
			throw new AsistenteNoRegistradoException("La persona no está registrada, no se borró ningún registro");
		participantes.remove(asistente.getDni());

	}

	/**
	 * 
	 * @param nombre
	 */
	private static void validarNombre(String nombre) {
		if (nombre == null || nombre.isBlank()) {
			throw new IllegalArgumentException("El nombre de la actividad no puede ser nulo ni vacío");
		}
	}

	/**
	 * 
	 * @param cupo
	 */
	private static void validarCupo(Integer cupo) {
		if (cupo == null || cupo <= 0) {
			throw new IllegalArgumentException("El cupo debe ser un número mayor a cero");
		}
	}

	/**
	 * 
	 * @param valorBase
	 */
	private void validarValorBase(Double valorBase) {
		if (valorBase == null || valorBase < 0) {
			throw new IllegalArgumentException("El valor base debe ser un número mayor o igaul a cero");
		}
	}

	public List<Asistente> getParticipantesOrdenados(Comparator<Asistente> criterio) {
		List<Asistente> lista = new ArrayList<>(this.participantes.values());
		lista.sort(criterio);
		return lista;
	}

	public Double getCostoEntrada(Acreditacion acreditacion) {
		return getArancel() * acreditacion.getArancel();
	}

	public void agregarAListaDeEspera(Asistente asistente)
			throws AsistenteNoRegistradoException, AsistenteRepetidoException {
		if (asistente == null)
			throw new AsistenteNoRegistradoException("Persona no registrada");

		if (participantes.containsKey(asistente.getDni()) || listaDeEspera.contains(asistente)) {
			throw new AsistenteRepetidoException("Persona repetida");
		}
		listaDeEspera.add(asistente);
	}

	public Integer getCantListaDeEspera() {
		return listaDeEspera.size();
	}

	public abstract Double getArancel();

}
