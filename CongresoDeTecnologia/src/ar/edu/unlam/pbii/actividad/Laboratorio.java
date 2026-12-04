package ar.edu.unlam.pbii.actividad;

public class Laboratorio extends Taller {

//	private Double valorBase;
	private Double incrementoEquipamiento = 2500.0;

	public Laboratorio(String nombreActividad, Integer cupoActividad, Double valorBase) {
		super(nombreActividad, cupoActividad, valorBase);

	}

	@Override
	public Double getArancel() {

		return (this.valorBase + this.incrementoEquipamiento);
	}

}
