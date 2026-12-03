package ar.edu.unlam.pbii.congreso;

import java.util.HashSet;
import java.util.Set;

public class Congreso {

	private String nombreCongreso;
	private Set<Asistente> asistentes = new HashSet<Asistente>();

	public Congreso(String nombreCongreso) {
		this.nombreCongreso = nombreCongreso;
	}

	public String getNombreCongreso() {
		return nombreCongreso;
	}

	public void registrarAsistente(Asistente asistente) throws AsistenteRepetidoException {
		for (Asistente asist : asistentes) {
			if (asistente.getDni().equals(asist.getDni())) {
				throw new AsistenteRepetidoException("El DNI ya ha sido registrado");
			}
		}
		asistentes.add(asistente);

	}

	public Set<Asistente> getAsistentesCongreso() {
		return this.asistentes;
	}

	public Integer getCantAsist() {
		// TODO Auto-generated method stub
		return this.asistentes.size();
	}

	public void inscribirEnActividad(Asistente asistente, Actividad actividad)
			throws AsistenteRepetidoException, CupoCompletoException, AsistenteNoRegistradoException {
		if (!asistentes.contains(asistente)) {
			throw new AsistenteNoRegistradoException("El asistente no está registrado");
		}
		actividad.inscribirParticipante(asistente);
	}
	
	public void borrarParticipante(Asistente asistente, Actividad actividad)
			throws AsistenteRepetidoException, CupoCompletoException, AsistenteNoRegistradoException {
		if (!asistentes.contains(asistente)) {
			throw new AsistenteNoRegistradoException("El asistente no está registrado");
		}
		actividad.eliminarParticipante(asistente);
	}
}
