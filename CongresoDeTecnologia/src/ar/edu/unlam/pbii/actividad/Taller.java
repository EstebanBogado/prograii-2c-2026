package ar.edu.unlam.pbii.actividad;

import ar.edu.unlam.pbii.congreso.Acreditacion;

public class Taller extends Actividad {


	public Taller(String nombreActividad, Integer cupoActividad, Double valorBase) {
		super(nombreActividad, cupoActividad, valorBase);

	}

	@Override
	public Double getArancel() {

		return this.valorBase;
	}

}
