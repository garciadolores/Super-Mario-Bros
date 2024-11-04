package Entidades.EntidadesDinamicas.Enemigos;

import java.awt.Rectangle;

import Entidades.EntidadesDinamicas.BolaDeFuego;
import Entidades.EntidadesDinamicas.EntidadDinamica;
import Entidades.EntidadesDinamicas.Jugador;
import Entidades.EntidadesEstaticas.EntidadEstatica;
import Fabricas.Sprite;
import Juego.Partida;
import Vistas.Observer;
import Vistas.ObserverEntidades;

import java.awt.Rectangle;

public abstract class Enemigo extends EntidadDinamica {

	protected int velocidadX;
	protected float velocidadY;
	protected int posicionX;
	protected float posicionY;
	protected int posicionInicial;
	protected Partida partida;
	protected int direccionX = 1;
	protected float direccionY = 1;
	protected boolean atravieza = false;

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
		setVelY(velocidadY + 0.5f);
		
	}

	public boolean estaEnElSuelo() {
		// Lógica para detectar si está en el suelo
		return false;
	}
	
	public void tick() {
		// Mover en base a la velocidad y la dirección
		posicionX += velocidadX;
		posicionY += velocidadY;
		
		// Aplicar gravedad si no está en el suelo
		gravedad();

		// Actualizar observadores (UI, etc.)
		this.observer.actualizar();
	}

	public void cambiarDireccion(){
		velocidadX= velocidadX*(-1);
	}

        @Override
	public Rectangle getBounds() {
		return new Rectangle(getPosX(),
				(int) getPosY(),
				ancho,
				alto);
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
				alto - 20);
	}

	public Rectangle getBoundsLeft() {
		return new Rectangle(getPosX(),
				(int) getPosY() + 4,
				4,
				alto - 20);
	}

	public Rectangle getBoundsBottom() {
		return new Rectangle(getPosX() + 8,
				(int) getPosY() + (alto / 2),
				16,
				alto / 2);
	}

	public Rectangle getBoundsLateral(){
        return new Rectangle( getPosX()-2,(int) getPosY(),ancho+4,alto/2);
	}

	public void reacomodar(int altBloque){
		if(!atravieza){
			posicionY = altBloque - alto;
			velocidadY=0;
		}
	}

	public void setPartida(Partida partida) {
		this.partida = partida;
	}
	public Partida getPartida() {
		return partida;
	}

    public abstract void visitar(Jugador jugador);

	public abstract void visitar(EntidadEstatica bloque);

	public abstract void visitar(BolaDeFuego bola);

	public abstract Observer getObserver();

	// public void registrarObserver(Observer observer) {
	// this.observer = observer;
	// }
}
