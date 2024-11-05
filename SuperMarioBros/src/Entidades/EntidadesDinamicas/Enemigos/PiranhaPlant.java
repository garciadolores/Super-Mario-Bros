package Entidades.EntidadesDinamicas.Enemigos;

import Comportamiento.Visitor;
import Entidades.EntidadesDinamicas.BolaDeFuego;
import Entidades.EntidadesDinamicas.Jugador;
import Entidades.EntidadesEstaticas.EntidadEstatica;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Juego.Partida;
import Vistas.Observer;

public class PiranhaPlant extends Enemigo implements Visitor {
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

	public Sprite getSprite() {
		return sprite;
	}

	public void registrarObserver(Observer observerEntidad) {
		observer = observerEntidad;
	}

	public Observer getObserver() {
		return observer;
	}

	public void tick() {
		cambiarDireccion();

		posicionY += ((int) velocidadY * 0.5f);
		this.observer.actualizar();
	}

	public void cambiarDireccion() {
		float delta = 0.03f;
		if (posicionY == posicionInicial) {
			velocidadY += delta;
		}
		if (posicionY == posicionInicial + alto) {
			velocidadY -= delta;
		}
	}

	@Override
	public void setObserver(Observer observerEntidad) {
		observer = observerEntidad;
	}

	@Override
	public void visitar(Jugador jugador) {
		jugador.recibirDanio(this);
	}

	public void visitar(EntidadEstatica bloque) {
		bloque.tocar(this);
	}

	public void visitar(BolaDeFuego bola) {
		bola.recibirDanio(this);
	}
}
