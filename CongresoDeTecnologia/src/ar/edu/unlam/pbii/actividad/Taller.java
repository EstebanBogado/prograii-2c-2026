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

	@Override
	public Double getCostoEntrada(Acreditacion acreditacion) {
		Double costoEntrada = getArancel();

		if (acreditacion.equals(Acreditacion.ALUMNO))
			return (costoEntrada * 0.50);

		if (acreditacion.equals(Acreditacion.AUSPICIANTE))
			return (costoEntrada * 0.0);

		return costoEntrada;
	}

}
