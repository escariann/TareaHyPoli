package main;

public class Departamento extends Propiedad{
	
	private Caracteristica caracteristica;
	
	public Departamento (int piso) {
		super ("Departamento", 550, 4);
		this.caracteristica = new Caracteristica("Piso", piso);
	}
	
	public Caracteristica getCaracteristica() {
		return caracteristica;
	}
	
	@Override
	
	public double calcularPrecio (int noches, int numHuespedes) {
		int extraCaracteristica = 0;
		if (caracteristica.getValor() >= 2) {
			extraCaracteristica = 100;
		}
		int extraHuespedes = 0;
		if (numHuespedes > huespedes) {
			extraHuespedes = numHuespedes - huespedes;
			
		}
		
		int costoExtraHuespedes = extraHuespedes * 100;
		return ((precioBase+ extraCaracteristica) * noches) + costoExtraHuespedes;
	}

}
