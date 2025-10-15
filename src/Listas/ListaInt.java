package Listas;

public class ListaInt {
	NodoInt primero;

	public ListaInt() {

	}

	public void imprimir()
	{
		NodoInt actual=this.primero;
		System.out.print("[");
		while( actual != null) {
			System.out.print(actual.elemento+" ");
			actual=actual.siguiente;
		}
		System.out.println("]");
	}
	public void agregarAdelante(int n) {
		NodoInt nuevo=new NodoInt(n);
		nuevo.siguiente=this.primero;
		this.primero=nuevo;

	}
	public int largo(){
		int cant=0;
		NodoInt actual=this.primero;
		while(actual != null) {
			cant++;
			actual=actual.siguiente;
		}

		return cant;
	}

	public void agregarAtras(int n) {
		NodoInt nuevo=new NodoInt(n);
		if(this.primero == null) {
			this.primero=nuevo;
			return;
		}
		NodoInt actual=this.primero;
		while(actual.siguiente != null) {
			actual=actual.siguiente;
		}
		actual.siguiente=nuevo;
	}
	public void agregarPorPosicion(int pos, int n) {
		int p=0;	
		NodoInt nuevo=new NodoInt(n);
		NodoInt actual=this.primero;
		while(actual != null && p != pos-1) {
			actual=actual.siguiente;
			p++;
		}
		if(actual != null) {
			nuevo.siguiente=actual.siguiente;
			actual.siguiente=nuevo;
		}
	}
	public void quitar(int e) {
		NodoInt actual=this.primero;
		while(actual.siguiente != null) 
		{
			if(actual.siguiente.elemento == e) {
				actual.siguiente=actual.siguiente.siguiente;
		}
		else{

			actual=actual.siguiente;
		}
	}
		if(this.primero.elemento == e) {
			this.primero=this.primero.siguiente;
		}

}











































}






























