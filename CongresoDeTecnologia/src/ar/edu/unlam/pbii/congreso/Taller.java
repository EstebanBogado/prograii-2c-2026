package ar.edu.unlam.pbii.congreso;

public class Taller extends Actividad {

	private Double valorBase;

	public Taller(String nombreActividad, Integer cupoActividad, Double valorBase) {
		super(nombreActividad, cupoActividad);
		if (valorBase == null || valorBase < 0) {
			throw new IllegalArgumentException("El arancel base no puede ser nulo ni negativo");
		}
		
		this.valorBase = valorBase;
	}

	@Override
	public Double getArancel() {

		return this.valorBase;
	}

	@Override
	public Double getCostoEntrada(Acreditacion acreditacion) {
		Double costoEntrada = valorBase;

		if (acreditacion == null)
			return null;

		if (acreditacion.equals(Acreditacion.ALUMNO))
			return (costoEntrada * 0.50);

		if (acreditacion.equals(Acreditacion.AUSPICIANTE))
			return 0.0;

		return costoEntrada;
	}

}
