package main;

public class Residencia extends Propiedad{
	
	private Caracteristica caracteristica;
	
	public Residencia (int cochera) {
		super ("Residencia", 650, 6);
		this.caracteristica = new Caracteristica ("Capacidad de cochera", cochera);
	}
	
	public Caracteristica getCaracteristica() {
		return caracteristica;
	}
	
	@Override
	
	public double calcularPrecio (int noches, int numHuespedes) {
		int extraCaracteristica = 0;
		if (caracteristica.getValor() >= 5) {
			extraCaracteristica = 100;
			
		}
		int extraHuespedes = 0;
		if (numHuespedes > huespedes) {
			extraHuespedes = numHuespedes - huespedes;
		}
		int costoExtraHuespedes = extraHuespedes * 100;
		return ((precioBase + extraCaracteristica) * noches ) + costoExtraHuespedes;
	}

}
