package ar.edu.unlam.pbii.congreso;

import java.util.HashSet;
import java.util.Set;

public abstract class Actividad {

	protected String nombreActividad;
	protected Integer cupoActividad;
	private Set<Asistente> participantes = new HashSet<Asistente>();

	public Actividad(String nombreActividad, Integer cupoActividad) {
		this.nombreActividad = nombreActividad;
		this.cupoActividad = cupoActividad;
	}

	public String getNombreAcividad() {

		return nombreActividad;
	}

	public Integer getCupoActividad() {

		return cupoActividad;
	}

	public void inscribirParticipante(Asistente asistente) {
		for (Asistente asist : participantes) {
			if (asistente.getDni().equals(asist.getDni()) || getCupoActividad() == participantes.size()) {
				return;
			}
		}
		participantes.add(asistente);

	}

	public void setCupoActividad(Integer cupo) {
		this.cupoActividad = cupo;
	}

	public Integer getCantParticipantes() {
		return this.participantes.size();
	}

	public abstract Double getArancel();

}
