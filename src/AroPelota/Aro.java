package AroPelota;
import java.awt.Image;

import entorno.Entorno;
import entorno.Herramientas;

public class Aro {
	double x, y, escala;
	Image img;
	private double bordeIzq, bordeDer, bordeSup,bordeInf;
	boolean seleccionada;
	
	public Aro(double x, double y) {
		this.x=x;
		this.y=y;
		this.escala=0.9;
		img=Herramientas.cargarImagen("descargaAro.png");
		this.seleccionada=false;
	}

	public void dibujar(Entorno entorno) {
		entorno.dibujarImagen(img, this.x, this.y, 0, this.escala);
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
