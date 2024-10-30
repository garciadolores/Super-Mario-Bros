package Entidades.EntidadesDinamicas.Enemigos;

import Comportamiento.Visitor;
import Entidades.EntidadesDinamicas.Jugador;
import Entidades.EntidadesEstaticas.EntidadEstatica;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Juego.Partida;
import Vistas.Observer;
import Juego.Partida;

public class PiranhaPlant extends Enemigo implements Visitor{
	protected Observer observer;
	protected int posicionX;
	protected float posicionY;
	protected AbstractFactory fabrica;
	protected boolean activo = true;

	public PiranhaPlant(Sprite sprite, int x, int y, Partida partida, AbstractFactory factory) {
		super(sprite, x, y, partida);
		posicionX = x;
		posicionY = y;
		velocidadY = 0; 
		posicionInicial = y;
		fabrica = factory;
		atravieza = true;
	}

	@Override
	public Sprite getSprite() {
		return new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Enemigos/PiranhaPlant.png");
	}

	public void setEstaActivo(boolean esta) {
		activo = esta;
	}
	
	public boolean estaActivo() {
		return activo;
	}
	
	@Override
	public int getPosX() {
		return posicionX;
	}

	@Override
	public float getPosY() {
		return posicionY;
	}

	public void registrarObserver(Observer observerEntidad) {
		observer = observerEntidad;
	}

	public Observer getObserver() {
		return observer;
	}
	
	public void tick() {
		// Mover en base a la velocidad y la dirección
		cambiarDireccion();
		
		posicionY += ((int)velocidadY * 0.5f);
		this.observer.actualizar();
	}
	
	public void cambiarDireccion() {
		//aceleracion
		float delta = 0.03f;
		
		
		//Llega al tope y baja
		if(posicionY == posicionInicial) {
			velocidadY += delta;
		}
		// Llega al fondo y sube
		if (posicionY == posicionInicial + alto) {
			velocidadY -= delta;
		}

	}

	@Override
	public void setObserver(Observer observerEntidad) {
		observer=observerEntidad;
	}

	@Override
	public void visitar(Jugador jugador) {
		jugador.recibirDanio(this);
	}

	public void visitar(EntidadEstatica bloque) {
		bloque.tocar(this);
	}
}
