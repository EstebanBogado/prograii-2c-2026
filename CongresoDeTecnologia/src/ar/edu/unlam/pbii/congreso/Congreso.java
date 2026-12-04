package ar.edu.unlam.pbii.congreso;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import ar.edu.unlam.pbii.actividad.Actividad;
import ar.edu.unlam.pbii.excepciones.AsistenteNoRegistradoException;
import ar.edu.unlam.pbii.excepciones.AsistenteRepetidoException;
import ar.edu.unlam.pbii.excepciones.CupoCompletoException;

public class Congreso {

	private String nombreCongreso;
	private Map<String, Asistente> asistentes = new HashMap<>();
	private Map<String, Actividad> actividades = new LinkedHashMap<String, Actividad>();

	public Congreso(String nombreCongreso) {
		this.nombreCongreso = nombreCongreso;
	}

	public String getNombreCongreso() {
		return nombreCongreso;
	}

	public void registrarAsistente(Asistente asistente) throws AsistenteRepetidoException {

		if (asistentes.containsKey(asistente.getDni())) {
			throw new AsistenteRepetidoException("El DNI ya ha sido registrado");
		}

		asistentes.put(asistente.getDni(), asistente);

	}

	public Map<String, Asistente> getAsistentesCongreso() {
		return new HashMap<>(this.asistentes);
	}

	public Integer getCantAsist() {
		// TODO Auto-generated method stub
		return this.asistentes.size();
	}

	public void inscribirEnActividad(Asistente asistente, Actividad actividad)
			throws AsistenteRepetidoException, CupoCompletoException, AsistenteNoRegistradoException {

		if (!asistentes.containsKey(asistente.getDni()))
			throw new AsistenteNoRegistradoException("El asistente no está registrado");

		actividad.inscribirParticipante(asistente);
	}

	public void borrarParticipante(Asistente asistente, Actividad actividad)
			throws AsistenteRepetidoException, CupoCompletoException, AsistenteNoRegistradoException {
		if (!asistentes.containsKey(asistente.getDni())) {
			throw new AsistenteNoRegistradoException("El asistente no está registrado");
		}
		actividad.eliminarParticipante(asistente);
	}

	public void agregarActividad(Actividad actividad) {
		if (actividad == null)
			throw new IllegalArgumentException("La actividad no puede estar en blanco");
		actividades.put(actividad.getNombreAcividad(), actividad);
	}

	public Double getRecaudacionTotal() {
		Double total = 0.0;
		for (Actividad a : actividades.values())
			total += a.getRacaudaciónActividad();
		return total;
	}
	
	public List<Asistente> getParticipantesOrdenados(Comparator<Asistente> criterio) {
		List<Asistente> lista = new ArrayList<>(this.asistentes.values());
		lista.sort(criterio);
		return lista;
	}
	
	
	
}
