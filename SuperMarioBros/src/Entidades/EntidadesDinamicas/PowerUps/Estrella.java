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
	// private int velocidadY = -1;
	private boolean subiendo = false;
	private int posFinal;
	private float posicionTope;

	public Estrella(Sprite sprite, int x, int y, AbstractFactory factory) {
		super(sprite, x, y);
		posicionX = x;
		posicionY = y;
		fabrica = factory;
		posicionTope = posicionY - 32;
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
		jugador.serAfectadoPowerUp(this);
	}

	@Override
	public void setObserver(Observer observerEntidad) {
		observer = observerEntidad;
	}

	@Override
	public void tick() {
		cambiarDireccion();
		if (subiendo && posicionY > posFinal) {
			posicionY += velocidadY; // Mueve hacia arriba
		} else {
			subiendo = false; // Deja de subir al alcanzar el tope
			stop(); // Detiene el hilo del PowerUp
		}

		// Actualiza la vista si es necesario
		if (observer != null) {
			observer.actualizar();
		}
	}

	public void cambiarDireccion() {
		subiendo = true;
		float delta = -0.03f;

		// Llega al tope y baja
		if (posicionY == posicionTope) {
			velocidadY += delta;
		}
		// Llega al fondo y sube
		if (posicionY <= posicionTope) {
			velocidadY += delta;
		}
	}

	public void subir() {
		// setSube(true);
		subiendo = true;
		// start(); // Inicia el movimiento del PowerUp en un hilo
		posicionY += -32;
	}
}
