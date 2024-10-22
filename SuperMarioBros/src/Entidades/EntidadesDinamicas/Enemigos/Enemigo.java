package Entidades.EntidadesDinamicas.Enemigos;

import java.awt.Rectangle;
import Entidades.EntidadesDinamicas.EntidadDinamica;
import Fabricas.Sprite;
import Juego.Partida;

public abstract class Enemigo extends EntidadDinamica {

	protected int velocidadX;
	protected float velocidadY;
	protected int posicionX;
	protected float posicionY;
	protected Partida partida;

	public Enemigo(Sprite sprite, int x, int y, Partida partida) {
		super(sprite, x, y);
		posicionX = x;
		posicionY = y;
		this.partida = partida;
	}

	public int getPosX() {
		return posicionX;
	}

	public float getPosY() {
		return posicionY;
	}

	public int getVelocidadX() {
		return velocidadX;
	}

	public float getVelocidadY() {
		return velocidadY;
	}

	public void setVelX(int velX) {
		velocidadX = velX;
	}

	public void setVelY(float velY) {
		velocidadY = velY;
	}

	public void gravedad() {
		setVelY(velocidadY + 0.5f);
	}

	public void tick() {

		posicionX = (getVelocidadX() + posicionX);
		posicionX = (int) (getVelocidadY() + posicionY);
		this.observer.actualizar();

		// Hasta que no este implementada las colisiones no hay gravedad
		gravedad();
	}

	public Rectangle getBounds() {
		return new Rectangle((int) (getPosX() + ancho / 2 - ancho / 4),
				(int) (getPosY() + alto / 2),
				ancho / 2,
				alto / 2);
	}

	public Rectangle getBoundsTop() {
		return new Rectangle(getPosX() + 8,
				(int) getPosY(),
				ancho / 2,
				alto / 2);
	}

	public Rectangle getBoundsRight() {
		return new Rectangle((int) getPosX() + ancho - 5,
				(int) getPosY() + 5,
				5,
				alto - 10);
	}

	public Rectangle getBoundsLeft() {
		return new Rectangle(getPosX(),
				(int) getPosY() + 4,
				4,
				alto - 10);
	}

	public Rectangle getBoundsBottom() {
		return new Rectangle(getPosX() + 8,
				(int) getPosY() + (alto / 2),
				16,
				alto / 2);
	}

	public void setPartida(Partida partida) {
		this.partida = partida;
	}
}
