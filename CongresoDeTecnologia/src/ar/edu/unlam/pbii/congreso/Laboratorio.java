package ar.edu.unlam.pbii.congreso;

public class Laboratorio extends Actividad {

	private Double valorBase;
	private Double incrementoEquipamiento = 2500.0;

	public Laboratorio(String nombreActividad, Integer cupoActividad, Double valorBase) {
		super(nombreActividad, cupoActividad);
		if (valorBase == null || valorBase < 0) {
			throw new IllegalArgumentException("El arancel base no puede ser nulo ni negativo");
		}
		this.valorBase = valorBase;
	}

	@Override
	public Double getArancel() {

		return (this.valorBase + this.incrementoEquipamiento);
	}

	@Override
	public Double getCostoEntrada(Acreditacion acreditacion) {
		Double costoEntrada = valorBase + incrementoEquipamiento;

		if (acreditacion == null)
			return null;

		if (acreditacion.equals(Acreditacion.ALUMNO))
			return (costoEntrada * 0.50);

		if (acreditacion.equals(Acreditacion.AUSPICIANTE))
			return 0.0;

		return costoEntrada;
	}

}
