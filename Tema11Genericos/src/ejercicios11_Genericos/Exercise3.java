package ejercicios11_Genericos;

public class Exercise3 {

	public void show() {
		Pareja2<Integer, Integer> parInteger;//Se sustituye T por Integer
		Pareja2<Number, Integer> parNumber;//Se sustituye T por Double
		Pareja2<Object, String> parString;//Se sustituye T por String
		Pareja2<Vehicle, Vehicle> parVehicle;//Se sustituye T por Vehicle

        parInteger = new Pareja2<>(80, 59);
        parNumber = new Pareja2<>(78.6, 60);
        parString = new Pareja2<>(new Vehicle(2, "cian"), "Clases genéricas");
        parVehicle = new Pareja2<>(new Vehicle(4, "azul"), new Vehicle(3, "rojo"));

        System.out.println("Grupo 1:");
        parInteger.mostrarTipos();
        parInteger.mismoTipo();
        
        System.out.println("Grupo 2:");
        parNumber.mostrarTipos();
        parNumber.mismoTipo();
        
        System.out.println("Grupo 3:");
        parString.mostrarTipos();
        parString.mismoTipo();
        
        System.out.println("Grupo 4:");
        parVehicle.mostrarTipos();
        parVehicle.mismoTipo();
	}
	
	public static void main(String[] args) {
		
		new Exercise3().show();
		
	}

}
