package Entidades.EntidadesDinamicas.Enemigos;

import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Juego.Partida;
import Vistas.Observer;
import java.awt.Rectangle;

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
    public Rectangle getBounds() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

	@Override
	public void setObserver(Observer observerEntidad) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'setObserver'");
	}

	@Override
	public void cambiarDireccion() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'cambiarDireccion'");
	}
}
