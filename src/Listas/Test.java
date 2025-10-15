package Listas;

public class Test {

	public static void main(String[] args) {
		ListaInt l=new ListaInt();
		l.imprimir();
		l.agregarAdelante(9);
		l.imprimir();
		l.agregarAdelante(5);
		l.imprimir();
		System.out.println(l.largo());
		l.agregarAtras(18);
		l.imprimir();

	}

}
