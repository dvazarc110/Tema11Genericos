package ejercicios11_Genericos;

public class Exercise2 {

	public void show() {
		Pareja<Integer, Integer> parInteger;//Se sustituye T por Integer
		Pareja<Double, Integer> parDouble;//Se sustituye T por Double
		Pareja<String, Vehicle> parString;//Se sustituye T por String
		Pareja<Vehicle, Vehicle> parVehicle;//Se sustituye T por Vehicle

        parInteger = new Pareja<>(80, 59);
        parDouble = new Pareja<>(78.6, 60);
        parString = new Pareja<>("Clases genéricas", new Vehicle(2, "cian"));
        parVehicle = new Pareja<>(new Vehicle(4, "azul"), new Vehicle(3, "rojo"));

        System.out.println("Grupo 1:");
        parInteger.mostrarTipos();
        parInteger.mismoTipo();
        
        System.out.println("Grupo 2:");
        parDouble.mostrarTipos();
        parDouble.mismoTipo();
        
        System.out.println("Grupo 3:");
        parString.mostrarTipos();
        parString.mismoTipo();
        
        System.out.println("Grupo 4:");
        parVehicle.mostrarTipos();
        parVehicle.mismoTipo();
	}
	
	public static void main(String[] args) {
		
		new Exercise2().show();
		
	}
}
