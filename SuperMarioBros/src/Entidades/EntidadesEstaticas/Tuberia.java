package Entidades.EntidadesEstaticas;

import Entidades.EntidadesDinamicas.Jugador;
import Entidades.EntidadesDinamicas.Enemigos.BuzzyBeetle;
import Entidades.EntidadesDinamicas.Enemigos.Goomba;
import Entidades.EntidadesDinamicas.Enemigos.KoopaTroopa;
import Entidades.EntidadesDinamicas.Enemigos.Lakitu;
import Entidades.EntidadesDinamicas.Enemigos.PiranhaPlant;
import Entidades.EntidadesDinamicas.Enemigos.Spiny;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Vistas.Observer;

public class Tuberia extends EntidadEstatica {
	protected Observer observer;
	protected int posicionX;
	protected int posicionY;
	protected AbstractFactory fabrica;

	public Tuberia(Sprite sprite, int x, int y, AbstractFactory factory) {
		super(sprite, x, y);
		posicionX = x;
		posicionY = y;
		fabrica = factory;
	}

	@Override
	public Sprite getSprite() {
		return new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Bloques/TuberiaCuerpo.png");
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
	public void tocar(BuzzyBeetle buzzyBeetle) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'tocar'");
	}

	@Override
	public void tocar(Goomba goomba) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'tocar'");
	}

	@Override
	public void tocar(KoopaTroopa koopa) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'tocar'");
	}

	@Override
	public void tocar(Lakitu lakitu) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'tocar'");
	}

	@Override
	public void tocar(PiranhaPlant plant) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'tocar'");
	}

	@Override
	public void tocar(Spiny spiny) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'tocar'");
	}

	@Override
	public void visitar(Jugador jugador) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'visitar'");
	}
}