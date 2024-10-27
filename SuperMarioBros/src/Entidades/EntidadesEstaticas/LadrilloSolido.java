package Entidades.EntidadesEstaticas;

import Entidades.EntidadesDinamicas.Jugador;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Vistas.Observer;

public class LadrilloSolido extends EntidadEstatica {
	protected Observer observer;
	protected int posicionX;
	protected int posicionY;
	protected AbstractFactory fabrica;

	public LadrilloSolido(Sprite sprite, int x, int y, AbstractFactory factory) {
		super(sprite, x, y);
		posicionX = x;
		posicionY = y;
		fabrica = factory;
	}

	@Override
	public Sprite getSprite() {
		return new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Bloques/Ladrillo.png");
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

	@Override
	public void visitar(Jugador jugador) {
		jugador.golpear(this);
	}

}