package ar.edu.unlam.pbii.congreso;

public class Laboratorio extends Actividad {

	private Double valorBase;
	private Double incrementoEquipamiento = 2500.0;

	public Laboratorio(String nombreActividad, Integer cupoActividad, Double valorBase) {
		super(nombreActividad, cupoActividad);
		this.valorBase = valorBase;
	}

	@Override
	public Double getArancel() {

		return (this.valorBase + this.incrementoEquipamiento);
	}

}
