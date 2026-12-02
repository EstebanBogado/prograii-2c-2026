package ar.edu.unlam.pbii.congreso;

public class Charla extends Actividad {
	private Double valorBase = 0.0;

	public Charla(String nombreActividad, Integer cupoActividad) {
		super(nombreActividad, cupoActividad);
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
