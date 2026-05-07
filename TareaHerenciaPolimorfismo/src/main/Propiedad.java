package main;

public class Propiedad {

	protected String nombre;
	protected double precioBase;
	protected int huespedes;
	
	public Propiedad (String nombre, double precioBase, int huespedes) {
		this.nombre = nombre;
		this.precioBase = precioBase;
		this.huespedes = huespedes;
		
	}
	//poli
	
	public double calcularPrecio (int noches, int numHuespedes) {
		return precioBase * noches;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public double getPrecioBase() {
		return precioBase;
	}
	
	public int getHuespedes() {
		return huespedes;
	}
	
}
