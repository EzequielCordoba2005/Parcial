package Modulo7;

public class PC {
	String serial; 
	String modelo; 
	String OS; 
	Componente[] componentes;
	
	public boolean esGamaAlta() {
		for(Componente c:this.componentes) {
			if(c.marca.calidad < 4) {
				return false;
			}
		}
		return true;
		// TODO Auto-generated method stub		return false;
	}
}
