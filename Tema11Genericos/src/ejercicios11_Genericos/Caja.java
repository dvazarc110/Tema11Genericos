package ejercicios11_Genericos;

public class Caja <T>{

	 private T attribute;//Declaramos un atributo de tipo T

	 public Caja(T attribute) {
		 this.attribute = attribute;
	 }

	 public T getAttribute() {
		 return attribute;
	 }

	 public void setAttribute(T attribute) {
		 this.attribute = attribute;
	 }
	 
	 public void show() {
		 System.out.printf("El tipo de T es %s", attribute.getClass().getSimpleName());
		 System.out.printf("  --->  Valor del atributo: %s\n", getAttribute());
	 }
}
