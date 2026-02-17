package ejercicios11_Genericos;

public class Exercise4 {

	public void show() {
		OperaMate<Integer> num1;
		OperaMate<Double> num2;
		
		num1 = new OperaMate<>(50);
		num2 = new OperaMate<>(30.4);
		
		System.out.println("Número 1:");
		System.out.printf("El número recíproco de %d es %.2f.\nY su fraccionario es: %.2f.\n\n", num1.getAttribute(), num1.getReciproco(), num1.fraction());
		
		System.out.println("Número 2:");
		System.out.printf("El número recíproco de %.2f es %f.\nY su fraccionario es: %.2f.\n", num2.getAttribute(), num2.getReciproco(), num2.fraction());

	}
	
	public static void main(String[] args) {

		new Exercise4().show();
		
	}

}
