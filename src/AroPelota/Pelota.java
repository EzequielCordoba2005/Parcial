package AroPelota;

import java.awt.Image;

import entorno.Entorno;
import entorno.Herramientas;

public class Pelota {
	double x, y, escala;
	Image img;
	private double bordeIzq, bordeDer, bordeSup,bordeInf;
	boolean seleccionada;
	boolean encestar;

	public Pelota(double x, double y) {
		this.x=x;
		this.y=y;
		this.escala=0.2;
		img=Herramientas.cargarImagen("pelota.png");
		this.seleccionada=false;
		this.encestar=false;
	}

	public void dibujar(Entorno entorno) {
		entorno.dibujarImagen(img, this.x, this.y, 0, this.escala);
	}

	public void caer() {
		if(this.encestar) {
			this.y +=5;
			if(this.y > 550) {
				this.y=500;
				this.x=550;
				this.encestar=false;
			}
		}
	}

	public double getBordeIzq() {
		this.bordeIzq=x-img.getWidth(null)/2*this.escala;
		return bordeIzq;
	}

	public double getBordeDer() {
		this.bordeDer=x+img.getWidth(null)/2*this.escala;
		return bordeDer;
	}

	public double getBordeSup() {
		this.bordeSup=y-img.getHeight(null)/2*this.escala;

		return bordeSup;
	}

	public double getBordeInf() {
		this.bordeInf=y+img.getHeight(null)/2*this.escala;
		return bordeInf;
	}


}
