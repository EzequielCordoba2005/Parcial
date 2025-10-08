package Modulo7;

public class Modulo7 {
	Laboratorio[] labos;
	
	public boolean gamaAlta() {
		for(Laboratorio la:this.labos) {
			for(PC p:la.computadoras) {
				if(p.esGamaAlta()) {
					return true;
				}
			}
		}
		
		return false;
		
	}
}
