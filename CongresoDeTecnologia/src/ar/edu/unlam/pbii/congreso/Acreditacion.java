package ar.edu.unlam.pbii.congreso;

public enum Acreditacion {
	GENERAL {
		@Override
		public Double getArancel() {

			return 1.0;
		}
	},
	ALUMNO {
		@Override
		public Double getArancel() {

			return 0.5;
		}
	},
	AUSPICIANTE {
		@Override
		public Double getArancel() {

			return 0.0;
		}

	},
	DISERTANTE {
		@Override
		public Double getArancel() {
			
			return 0.75;
		}
	};

	public abstract Double getArancel();

}
