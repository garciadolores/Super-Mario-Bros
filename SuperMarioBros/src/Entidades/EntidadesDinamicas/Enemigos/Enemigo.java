package Entidades.EntidadesDinamicas.Enemigos;

import java.awt.Rectangle;
import Entidades.EntidadesDinamicas.EntidadDinamica;
import Entidades.EntidadesEstaticas.EntidadEstatica;
import Fabricas.Sprite;
import Juego.Partida;
import Vistas.Observer;
import Vistas.PanelPantallaPartida;

public abstract class Enemigo extends EntidadDinamica {

	protected int velocidadX;
	protected float velocidadY;
	protected int posicionX;
	protected float posicionY;
	protected int posicionInicial;
	protected Partida partida;
	protected int direccionX = 1;
	protected float direccionY = 1;

	public Enemigo(Sprite sprite, int x, int y, Partida partida) {
		super(sprite, x, y);
		posicionX = x;
		posicionY = y;
		posicionInicial = posicionX;
		velocidadX = -1;
		this.partida = partida;
	}

	public void setPosX(int pos) {
		posicionX = pos;
	}

	public void setPosY(float pos) {
		posicionY = pos;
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
		if (!estaEnElSuelo()) {
			setVelY(velocidadY + 0.5f);
		}
	}

	public boolean estaEnElSuelo() {
		// Lógica para detectar si está en el suelo
		return false; // Implementar colisión con el suelo
	}

	public void tick() {
		// Mover en base a la velocidad y la dirección
		posicionX += velocidadX;
		posicionY += velocidadY;

		// // Detectar colisiones con los límites del nivel
		// if (haColisionadoConLadoDerecho() || haColisionadoConLadoIzquierdo()) {
		// cambiarDireccion();
		// }
		// Aplicar gravedad si no está en el suelo
		// gravedad();

		// Actualizar observadores (UI, etc.)
		// this.observer.actualizar();
	}

	// public boolean haColisionadoConLadoDerecho(PanelPantallaPartida panel) {
	// Límite derecho del nivel es el ancho total del panelPartida
	// return (posicionX >= panel.getLimiteDerecho() - ancho);
	// }

	// public boolean haColisionadoConLadoIzquierdo(PanelPantallaPartida panel) {
	// Límite izquierdo es 0
	// return (posicionX <= panel.getLimiteIzquierdo());
	// }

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

	// public void registrarObserver(Observer observer) {
	// this.observer = observer;
	// }

}