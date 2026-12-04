package ar.edu.unlam.pbii.congreso;

import ar.edu.unlam.pbii.actividad.Actividad;

public class Disertacion extends Actividad {
	private Double extraDisertante = 5000.0;

	public Disertacion(String nombreActividad, Integer cupoActividad, Double valorBase) {
		super(nombreActividad, cupoActividad, valorBase);
		// TODO Auto-generated constructor stub
	}

	@Override
	public Double getArancel() {
		return (this.valorBase + this.extraDisertante);
	}

}
