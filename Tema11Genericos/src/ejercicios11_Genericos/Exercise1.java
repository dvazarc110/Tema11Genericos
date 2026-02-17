package ejercicios11_Genericos;

public class Exercise1 {

	public void show() {
		Caja<Integer> genInteger;//Se sustituye T por Integer
		Caja<Double> genDouble;//Se sustituye T por Double
		Caja<String> genString;//Se sustituye T por String
		Caja<Vehicle> genVehicle;//Se sustituye T por Vehicle

        genInteger = new Caja<Integer>(80);
        genDouble = new Caja<Double>(78.6);
        genString = new Caja<String>("Clases genéricas");
        genVehicle = new Caja<Vehicle>(new Vehicle(4, "azul"));

        genInteger.show();
        genDouble.show();
        genString.show();
        genVehicle.show();
	}
	
	public static void main(String[] args) {
		
		new Exercise1().show();
		
	}

}
