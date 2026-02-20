package ejercicios11_Genericos;

public class AccesoPuntual <T extends Number>{

	Bono bono;
	private T precio;
	int numacti;
	
	public AccesoPuntual(int actividades, Bono bono, T precio) {
		this.numacti = actividades;
		this.bono = bono;
		this.precio = precio;
	}
	
	public double calcularPrecio() throws Exception {
		double total;
		total = switch(this.bono.name()) {
			case "MINIMO" -> (precio.doubleValue() / 3)*this.numacti;
			case "NORMAL" -> (precio.doubleValue() / 2)*this.numacti;
			case "COMPLETO" -> (precio.doubleValue() - ((precio.doubleValue()-precio.intValue())*2))*this.numacti;
			default -> throw new Exception("Bono no definido");
		};
		
		return total;
	}
	
	public String toString() {
		String info = "";
		
		try {
			info = info.concat(String.format("Bono: %-10s Precio por actividad: %4.2f Numero de actividades: %2d Precio total: %4.2f", this.bono.name().substring(0, 1).concat((this.bono.name().substring(1)).toLowerCase()), this.precio.doubleValue(), this.numacti, calcularPrecio()));
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		return info;
	}
}
