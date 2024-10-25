package Entidades.EntidadesDinamicas.Enemigos;

import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Vistas.Observer;
import Juego.Partida;

public class KoopaTroopa extends Enemigo {
	protected Observer observer;
	protected int posicionX;
	protected float posicionY;
	protected AbstractFactory fabrica;
	protected boolean retraido=false;

	public KoopaTroopa(Sprite sprite, int x, int y, Partida partida, AbstractFactory factory) {
		super(sprite, x, y, partida);
		posicionX = x;
		posicionY = y;
		fabrica = factory;
	}

	public interface EstadoKoopaTroopa {
	     void setSpriteMovimientoDerecha();
		 void setSpriteMovimientoIzquierda();
		 void cambiarEstado();
	}

	@Override
	public Sprite getSprite() {
		return new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Enemigos/KoopaTroopa.png");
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
	public void tick() {
		// Mover en base a la velocidad y la dirección
		cambiarDireccion();
		posicionX += velocidadX;
		posicionY += velocidadY;

		// Actualizar observadores (UI, etc.)
		this.observer.actualizar();
	}

	public void cambiarDireccion() {
		int rango = 32;
		int recorrido = Math.abs(posicionInicial - posicionX);

		if (recorrido > rango) {
			velocidadX *= -1; // Cambia la dirección en X cuando colisiona
		}

	}
	
	public boolean getRetraido(){
		return retraido;
	}
	public void colision(){
		retraido=true;
		velocidadX=0;
		this.sprite= new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Enemigos/KoopaTroopaRetraido.png");

	}
}
