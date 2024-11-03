package Entidades.EntidadesEstaticas;

import Entidades.EntidadesDinamicas.Enemigos.BuzzyBeetle;
import Entidades.EntidadesDinamicas.Enemigos.Goomba;
import Entidades.EntidadesDinamicas.Enemigos.KoopaTroopa;
import Entidades.EntidadesDinamicas.Enemigos.Lakitu;
import Entidades.EntidadesDinamicas.Enemigos.PiranhaPlant;
import Entidades.EntidadesDinamicas.Enemigos.Spiny;
import Entidades.EntidadesDinamicas.PowerUps.PowerUp;
import Entidades.EntidadesDinamicas.Jugador;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Juego.Partida;
import Vistas.Observer;
import Vistas.PanelPantallaPartida;

public class BloqueDePregunta extends EntidadEstatica {

	protected Observer observer;
	protected int posicionX;
	protected int posicionY;
	protected AbstractFactory fabrica;
	protected boolean golpeado = false;
	protected PowerUp powerUp;
	protected boolean activo = true;

	public BloqueDePregunta(Sprite sprite, int x, int y, AbstractFactory factory, PowerUp powerUp) {
		super(sprite, x, y);
		posicionX = x;
		posicionY = y;
		fabrica = factory;
		// this.partida = partida;
		this.powerUp = powerUp;
	}

	@Override
	public Sprite getSprite() {
		return new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Bloques/BloqueDePregunta.gif");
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

	public void setPowerUp(PowerUp pu) {
		this.powerUp = pu;
	}

	public PowerUp getPowerUp() {
		return powerUp;
	}

	public void liberarPowerUp() {
		if (!golpeado) { // Solo lo libera si no ha sido golpeado previamente
			golpeado = true;
			powerUp.setSube(true);
			// powerUp.setY(posicionY - 32);
			// powerUp.subir();
			System.out.println("llegue");
			// powerUp.activarMovimiento(); // Opcional: método para hacer que el power-up
			// suba o se mueva
		}
	}

	@Override
	public void visitar(Jugador jugador) {
		jugador.golpear(this);
	}

	/*
	 * public void visitar(Jugador jugador) {
	 * if (!golpeado) {
	 * liberarPowerUp(); // Método para hacer que el power-up salga
	 * }
	 * }
	 */

	@Override
	public void tocar(BuzzyBeetle buzzyBeetle) {
		if (buzzyBeetle.getBoundsBottom().intersects(this.getBounds())) {
			buzzyBeetle.setVelY(0);
			buzzyBeetle.setPosY((int) this.getPosY() - buzzyBeetle.getAlto());
		}

		if (buzzyBeetle.getBoundsRight().intersects(this.getBounds()) ||
				buzzyBeetle.getBoundsLeft().intersects(this.getBounds())) {
			buzzyBeetle.cambiarDireccion();
		}
	}

	@Override
	public void tocar(Goomba goomba) {
		if (goomba.getBoundsBottom().intersects(this.getBounds())) {
			goomba.setVelY(0);
			goomba.setPosY((int) this.getPosY() - goomba.getAlto());
		}

		if (goomba.getBoundsRight().intersects(this.getBounds()) ||
				goomba.getBoundsLeft().intersects(this.getBounds())) {
			goomba.cambiarDireccion();
		}
	}

	@Override
	public void tocar(KoopaTroopa koopa) {
		if (koopa.getBoundsBottom().intersects(this.getBounds())) {
			koopa.setVelY(0);
			koopa.setPosY((int) this.getPosY() - koopa.getAlto());
		}

		if (koopa.getBoundsRight().intersects(this.getBounds()) ||
				koopa.getBoundsLeft().intersects(this.getBounds())) {
			koopa.cambiarDireccion();
		}
	}

	@Override
	public void tocar(Lakitu lakitu) {
		if (lakitu.getBoundsBottom().intersects(this.getBounds())) {
			lakitu.setVelY(0);
			lakitu.setPosY((int) this.getPosY() - lakitu.getAlto());
		}

		if (lakitu.getBoundsRight().intersects(this.getBounds()) ||
				lakitu.getBoundsLeft().intersects(this.getBounds())) {
			lakitu.cambiarDireccion();
		}
	}

	@Override
	public void tocar(PiranhaPlant plant) {

	}

	@Override
	public void tocar(Spiny spiny) {
		if (spiny.getBoundsBottom().intersects(this.getBounds())) {
			spiny.setVelY(0);
			spiny.setPosY((int) this.getPosY() - spiny.getAlto());
		}

		if (spiny.getBoundsRight().intersects(this.getBounds()) ||
				spiny.getBoundsLeft().intersects(this.getBounds())) {
			spiny.cambiarDireccion();
		}
	}

	public void desactivar() {
		activo = false;
		sprite = new Sprite("/ImagenesEntidades/Mario/Bloques/BloqueDePreguntaApagado.png");
		this.observer.actualizar();
	}

	public boolean estaActivo() {
		return activo;
	}

}
