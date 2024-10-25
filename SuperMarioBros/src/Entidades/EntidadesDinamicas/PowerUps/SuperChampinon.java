package Entidades.EntidadesDinamicas.PowerUps;

import Comportamiento.Visitor;
import Entidades.EntidadesDinamicas.Jugador;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Vistas.Observer;

public class SuperChampinon extends PowerUp implements Visitor {
	protected int posicionX;
	protected float posicionY;
	protected Observer observer;
	protected AbstractFactory fabrica;

	public SuperChampinon(Sprite sprite, int x, int y, AbstractFactory factory) {
		super(sprite, x, y);
		fabrica = factory;
		posicionX = x;
		posicionY = y;
	}

	@Override
	public int getPosX() {
		return posicionX;
	}

	@Override
	public float getPosY() {
		return posicionY;
	}

	@Override
	public void visitar(Jugador jugador) {
		jugador.serAfectadoPowerUp(this);
	}

	public Observer getObserver() {
		return observer;
	}


	@Override
	public void setObserver(Observer observerEntidad) {
		observer = observerEntidad;
	}	
}
