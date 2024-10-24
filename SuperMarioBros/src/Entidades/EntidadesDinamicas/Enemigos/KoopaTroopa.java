package Entidades.EntidadesDinamicas.Enemigos;

import Entidades.EntidadesDinamicas.EstadoMarioNormal;
import Entidades.EntidadesDinamicas.Enemigos.KoopaTroopa.EstadosKoopaTroopa;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Vistas.Observer;
import Juego.Partida;

public class KoopaTroopa extends Enemigo {
	protected Observer observer;
	protected int posicionX;
	protected float posicionY;
	protected AbstractFactory fabrica;
	protected EstadosKoopaTroopa estado;

	public KoopaTroopa(Sprite sprite, int x, int y, Partida partida, AbstractFactory factory) {
		super(sprite, x, y, partida);
		posicionX = x;
		posicionY = y;
		fabrica = factory;
		this.estado = new EstadoKPNormal(this);

	}

	public interface EstadosKoopaTroopa {

		void tick();

	}

	public void setSprite(Sprite sprite) {
		this.sprite = sprite;
	}

	@Override
	public Sprite getSprite() {
		return new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/EstadosKP/KPMoviendoseADerecha.gif");
	}

	@Override
	public int getPosX() {
		return posicionX;
	}

	@Override
	public float getPosY() {
		return posicionY;
	}

	// public void registrarObserver(Observer observerEntidad) {
	// observer = observerEntidad;
	// }

	public Observer getObserver() {
		return observer;
	}

	@Override
	public void setObserver(Observer observerEntidad) {
		observer = observerEntidad;

	}

	public void tick() {
		estado.tick();
	}

	public void cambiarDireccion() {
		int rango = 32;
		int recorrido = Math.abs(posicionInicial - posicionX);

		if (recorrido > rango) {
			velocidadX *= -1; // Cambia la dirección en X cuando colisiona
		}

	}
}
