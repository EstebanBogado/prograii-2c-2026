package ar.edu.unlam.pbii.excepciones;

public class AsistenteNoRegistradoException extends Exception {

	private static final long serialVersionUID = 1L;

	public AsistenteNoRegistradoException(String mensaje) {
		super(mensaje);
	}

}
