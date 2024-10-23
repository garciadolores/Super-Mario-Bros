package Entidades.EntidadesDinamicas.Enemigos;

import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Vistas.Observer;
import Juego.Partida;

public class BuzzyBeetle extends Enemigo {
	protected Observer observer;
	protected int posicionX;
	protected float posicionY;
	protected AbstractFactory fabrica;

	public BuzzyBeetle(Sprite sprite, int x, int y, Partida partida, AbstractFactory factory) {
		super(sprite, x, y, partida);
		posicionX = x;
		posicionY = y;
		fabrica = factory;
	}

	@Override
	public Sprite getSprite() {
		return new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Enemigos/BuzzyBeetle.png");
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

	@Override
	public void setObserver(Observer observerEntidad) {
		observer = observerEntidad;
	}
}
