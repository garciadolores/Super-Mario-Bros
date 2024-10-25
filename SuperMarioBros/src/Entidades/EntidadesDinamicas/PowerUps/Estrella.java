package Entidades.EntidadesDinamicas.PowerUps;

import Comportamiento.Visitor;
import Entidades.EntidadesDinamicas.EstadoEstrella;
import Entidades.EntidadesDinamicas.Jugador;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Vistas.Observer;

public class Estrella extends PowerUp implements Visitor {
	protected int posicionX;
	protected float posicionY;
	protected Observer observer;
	protected AbstractFactory fabrica;

	public Estrella(Sprite sprite, int x, int y, AbstractFactory factory) {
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
	public void visitar(Jugador jugador) {
		jugador.cambiarEstado(new EstadoEstrella(jugador));
		jugador.serAfectadoPowerUp(this);
	}

	@Override
	public void setObserver(Observer observerEntidad) {
		observer = observerEntidad;
	}

}
