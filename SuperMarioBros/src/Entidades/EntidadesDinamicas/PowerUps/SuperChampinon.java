package Entidades.EntidadesDinamicas.PowerUps;

import Fabricas.AbstractFactory;
import Fabricas.MarioFactory;
import Fabricas.Sprite;
import Vistas.Observer;

public class SuperChampinon extends PowerUp {
	protected int posicionX;
	protected float posicionY;
	protected Observer observer;
	protected AbstractFactory fabrica;

	public SuperChampinon(Sprite sprite, int x, int y, AbstractFactory factory) {
		super(sprite, x, y);
		fabrica = factory;
	}

	@Override
	public int getPosX() {
		return posicionX;
	}

	@Override
	public float getPosY() {
		return posicionY;
	}

}
