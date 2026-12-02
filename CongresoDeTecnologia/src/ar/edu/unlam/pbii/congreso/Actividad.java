package ar.edu.unlam.pbii.congreso;

import java.util.HashSet;
import java.util.Set;

public abstract class Actividad {

	protected String nombreActividad;
	protected Integer cupoActividad;
	protected Double recaudacionActividad = 0.0;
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

	public void inscribirParticipante(Asistente asistente) throws AsistenteRepetidoException, CupoCompletoException {

		for (Asistente asist : participantes) {
			if (asistente.getDni().equals(asist.getDni())) {
				throw new AsistenteRepetidoException("Este participante ya se encuentra inscripto");
			}
			if (getCupoActividad() == participantes.size()) {
				throw new CupoCompletoException("Este evento está completo");
			}
		}

		participantes.add(asistente);
		recaudacionActividad += getCostoEntrada(asistente.getAcreditacion());
	}

	public void setCupoActividad(Integer cupo) {
		this.cupoActividad = cupo;
	}

	public Integer getCantParticipantes() {
		return this.participantes.size();
	}

	public abstract Double getCostoEntrada(Acreditacion acreditacion);

	public Double getRacaudaciónActividad() {
		return recaudacionActividad;
	}

	public abstract Double getArancel();

}
