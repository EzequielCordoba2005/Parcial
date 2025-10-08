package Veterinaria;

public class Veterinaria {
	public Atencion[] atenciones;

	public int atencionesCriticas(int antiguedadMinima) {
		int cant=0;
		for(Atencion at:this.atenciones) {
			if(at.tieneVetAn(antiguedadMinima) ) {
				cant ++;
			}
		}
		return cant;
	}

	public String medicamentoEspecificoMasUsado() {
		String maxUsado=atenciones[0].medicamentos[0].tipoDeAnimal;
		int cantMax=cantVeces(maxUsado);
		for(Atencion at:this.atenciones) {
			for(Medicamento me:at.medicamentos) {
				if(cantVeces(me.tipoDeAnimal) > cantMax) {
					cantMax=cantVeces(me.tipoDeAnimal);
					maxUsado=me.tipoDeAnimal;
				}
			}
		}
		return maxUsado;
	}

	private int cantVeces(String tipoDeAnimal) {
		int cant=0;
		for(Atencion a:this.atenciones) {
			for(Medicamento m:a.medicamentos) {
				if(m.tipoDeAnimal.equals(tipoDeAnimal)) {
					cant++;
				}
			}
		}
		return cant;
				
	}
}
