package ejercicios11_Genericos;

public class Main5 {

	public void show() {
		AccesoPuntual accDou1 = new AccesoPuntual(5, Bono.COMPLETO, 4.53);
		AccesoPuntual accDou2 = new AccesoPuntual(5, Bono.NORMAL, 4.53);
		AccesoPuntual accDou3 = new AccesoPuntual(5, Bono.MINIMO, 4.53);
		
		AccesoPuntual accInt1 = new AccesoPuntual(5, Bono.COMPLETO, 4);
		AccesoPuntual accInt2 = new AccesoPuntual(5, Bono.NORMAL, 4);
		AccesoPuntual accInt3 = new AccesoPuntual(5, Bono.MINIMO, 4);
		
		System.out.println("Accesos puntuales con Double:");
		System.out.printf("\n%s", accDou1.toString());
		System.out.printf("\n%s", accDou2.toString());
		System.out.printf("\n%s", accDou3.toString());
		
		System.out.println("\n\nAccesos puntuales con Integer:");
		System.out.printf("\n%s", accInt1.toString());
		System.out.printf("\n%s", accInt2.toString());
		System.out.printf("\n%s", accInt3.toString());
	}
	
	public static void main(String[] args) {
		new Main5().show();
	}

}
