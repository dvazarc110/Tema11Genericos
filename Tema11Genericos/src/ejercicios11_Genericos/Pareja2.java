package ejercicios11_Genericos;

public class Pareja2<T, V extends T> {

	private T attribute1;
	private V attribute2;
	
	public Pareja2 (T attribute1, V attribute2 ) {
		this.attribute1 = attribute1;
		this.attribute2 = attribute2;
	}
	
	public T getAttribute1() {
        return attribute1;
    }

    public V getAttribute2() {
        return attribute2;
    }
    
    public void mostrarTipos() {
        System.out.printf("El tipo de T es %s\n", attribute1.getClass().getSimpleName());
        System.out.printf("El tipo de V es %s\n\n", attribute2.getClass().getSimpleName());
    }
    
    public void mismoTipo() {
    	if((attribute1.getClass().getSimpleName()).equalsIgnoreCase(attribute2.getClass().getSimpleName())) {
    		System.out.println("Ambos elementos tienen el mismo tipo\n\n");
    	}else {
    		System.out.println("Los elementos tienen tipos distintos\n\n");
    	}
    }
    
}
