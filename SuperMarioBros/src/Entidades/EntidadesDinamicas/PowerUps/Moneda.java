package Entidades.EntidadesDinamicas.PowerUps;

import Fabricas.AbstractFactory;
import Fabricas.MarioFactory;
import Fabricas.Sprite;
import Vistas.Observer;

public class Moneda extends PowerUp {
	protected Observer observer;
	protected int posicionX;
	protected int posicionY;
	protected AbstractFactory fabrica;

	public Moneda(Sprite sprite, int x, int y, AbstractFactory factory) {
		super(sprite, x, y);
		posicionX = x;
		posicionY = y;
		fabrica = factory;
	}

	@Override
	public int getPosX() {
		return posicionX;
	}

	@Override
	public int getPosY() {
		return posicionY;
	}

	public void registrarObserver(Observer observerEntidad) {
		observer = observerEntidad;
	}
}
