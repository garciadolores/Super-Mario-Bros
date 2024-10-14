package Entidades.EntidadesDinamicas;

import Fabricas.Sprite;
import Juego.EntidadJugador;
import Vistas.Observer;

public class Jugador extends EntidadDinamica implements EntidadJugador{

	protected int puntaje;
	protected Observer observer;
	protected int posicionX;
	protected int posicionY;
	protected int velocidad;
	
	public Jugador(Sprite sprite, int x, int y) {
		super(sprite, x, y);
		posicionX = x;
		posicionY = y;
		puntaje = 0;
	}

	public void registrarObserver(Observer observerJugador) {
		observer = observerJugador;
	}

	@Override
	public int getPosX() {
		return posicionX;
	}

	@Override
	public int getPosY() {
		return posicionY;
	}

	@Override
	public int getPuntaje() {
		return puntaje;
	}

	@Override
	public int getVelocidad() {
		return velocidad;
	}

	@Override
	public Sprite getSprite() {
		return new Sprite("/ImagenesEntidades/Mario.png");
	}


	
}