package ar.edu.unlam.pbii.actividad;

import ar.edu.unlam.pbii.congreso.Acreditacion;

public class Charla extends Actividad {

	public Charla(String nombreActividad, Integer cupoActividad, Double valorBase) {
		super(nombreActividad, cupoActividad, valorBase);
	}

	@Override
	public Double getArancel() {

		return this.valorBase;
	}

	@Override
	public Double getCostoEntrada(Acreditacion acreditacion) {
		
		Double costoEntrada = valorBase;
		return costoEntrada;
	}

}
