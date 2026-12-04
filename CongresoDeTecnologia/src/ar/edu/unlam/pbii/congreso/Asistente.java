package ar.edu.unlam.pbii.congreso;

import java.util.Objects;

public class Asistente implements Comparable<Asistente> {

	private String dni;
	private String nombreAsistente;
	private String apellidoAsistente;
	private Acreditacion acreditacion;

	public Asistente(String dni, String nombreAsistente, String apellidoAsistente) {
		validarDNI(dni);
		this.dni = dni;
		this.nombreAsistente = nombreAsistente;
		this.apellidoAsistente = apellidoAsistente;
		this.acreditacion = Acreditacion.GENERAL;

	}

	private void validarDNI(String dni) {
		if (dni == null || dni.isBlank())
			throw new IllegalArgumentException("");
	}

	public String getDni() {
		return dni;
	}

	public String getNombreAsistente() {
		return nombreAsistente;
	}

	public String getApellidoAsistente() {
		return apellidoAsistente;
	}

	public void setAcreditacion(Acreditacion acreditacion) {

		if (acreditacion == null)
			throw new IllegalArgumentException("El valor de la acreditación no puede ser nulo ni estar en blanco");
		this.acreditacion = acreditacion;

	}

	public Acreditacion getAcreditacion() {
		return this.acreditacion;
	}

	@Override
	public int hashCode() {
		return Objects.hash(dni);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Asistente other = (Asistente) obj;
		return Objects.equals(dni, other.dni);
	}

	@Override
	public int compareTo(Asistente otro) {
		int resultado = this.apellidoAsistente.compareTo(otro.apellidoAsistente);
		if (resultado == 0) {
			resultado = this.nombreAsistente.compareToIgnoreCase(otro.nombreAsistente);
		}
		if (resultado == 0) {
			resultado = this.dni.compareToIgnoreCase(otro.dni);
		}
		return resultado;
	}

	@Override
	public String toString() {
		return "Asistente dni= " + dni + ", nombreAsistente= " + nombreAsistente + ", apellidoAsistente= "
				+ apellidoAsistente + ", acreditacion= " + acreditacion + "\n";
	}

}
