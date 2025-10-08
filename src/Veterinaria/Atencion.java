package Veterinaria;

public class Atencion {
	public Veterinario[] veterinarios;
	public Mascota[] mascotas;
	public Medicamento[] medicamentos;
	
	
	public boolean tieneVetAn(int antiguedadMinima) {
		// TODO Auto-generated method stub
		for(Veterinario v:this.veterinarios) {
			if(v.antiguedad >= antiguedadMinima) {
				return true;
			}
		}
		return false;
	}
 
}
