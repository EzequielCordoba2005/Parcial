package AroPelota;


import java.awt.Color;

import entorno.Entorno;
import entorno.InterfaceJuego;

public class Juego extends InterfaceJuego
{
	// El objeto Entorno que controla el tiempo y otros
	private Entorno entorno;
	Pelota pelota;
	Aro aro;
	
	// Variables y métodos propios de cada grupo
	// ...
	
	Juego()
	{
		// Inicializa el objeto entorno
		this.entorno = new Entorno(this, "Proyecto para TP", 800, 600);
		
		// Inicializar lo que haga falta para el juego
		// ...
        pelota=new Pelota(550.0, 500.0);
        aro=new Aro(200.0, 250.0);
		// Inicia el juego!
		this.entorno.iniciar();
	}

	/**
	 * Durante el juego, el método tick() será ejecutado en cada instante y 
	 * por lo tanto es el método más importante de esta clase. Aquí se debe 
	 * actualizar el estado interno del juego para simular el paso del tiempo 
	 * (ver el enunciado del TP para mayor detalle).
	 */
	public void tick()
	{
		// Procesamiento de un instante de tiempo
		// ...
		pelota.dibujar(entorno);
		aro.dibujar(entorno);
		if (entorno.estaPresionado(entorno.BOTON_IZQUIERDO)
				&& seleccionada(pelota)) {
			pelota.seleccionada=true;
			arrastrar();
		}
		else {
			pelota.seleccionada=false;
		}
		//System.out.println(pelota.getBordeInf()+"  "+aro.getBordeSup()+"  "+Math.abs(pelota.getBordeInf()-aro.getBordeSup()));
		if(Math.abs(pelota.getBordeInf()-aro.getBordeSup()) > 20 && 
				(pelota.x > aro.getBordeIzq() && pelota.x < aro.getBordeDer()) &&
				!pelota.encestar ) {
			pelota.encestar=true;
		}
		else {
			pelota.encestar=false;
			
		}
		if(pelota.encestar) {
			pelota.caer();
		}
	}
	public boolean seleccionada(Pelota p) {
		double cursorX=entorno.mouseX();
		double cursorY=entorno.mouseY();
		return cursorX > pelota.getBordeIzq() &&
			   cursorX < pelota.getBordeDer() &&
			   cursorY > pelota.getBordeSup() &&
			   cursorY < pelota.getBordeInf();
	}
	public void arrastrar() {
		pelota.x=entorno.mouseX();
		pelota.y=entorno.mouseY();
		
	}

	@SuppressWarnings("unused")
	public static void main(String[] args)
	{
		Juego juego = new Juego();
	}
}
