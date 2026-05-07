package main;

public class CasaPlaya extends Propiedad {
	
	private Caracteristica caracteristica;
	
	public CasaPlaya (int metrosPlaya) {
		super ("Casa Playa", 450, 5);
		this.caracteristica = new Caracteristica("Metros a la playa", metrosPlaya);
	}
	
	public Caracteristica getCaracteristica() {
		return caracteristica;
	}
	
@Override

public double calcularPrecio(int noches, int numHuespedes) {
	int extraCaracteristica = 0;
	
	if (caracteristica.getValor() <= 30) {
		extraCaracteristica = 100;
	}
	
	int extraHuespedes = 0;
	
	if (numHuespedes > huespedes) {
		extraHuespedes = numHuespedes - huespedes;
		
	}
	
	int costoExtraHuespedes = extraHuespedes * 100;
			return ((precioBase + extraCaracteristica) * noches) + costoExtraHuespedes;
	
}

}
