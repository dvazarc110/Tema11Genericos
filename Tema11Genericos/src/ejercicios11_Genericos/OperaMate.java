package ejercicios11_Genericos;

public class OperaMate<T extends Number> {

	private T attribute;

	public OperaMate(T attribute) {
		this.attribute = attribute;

	}

	public T getAttribute() {
		return attribute;
	}
	
	public double getReciproco() {
		return 1 / attribute.doubleValue();
	}
	
	public double fraction() {
        return attribute.doubleValue() - attribute.intValue(); //Se pueden emplear métodos de la clase Number
    }
}
