package Entidades.EntidadesDinamicas;

import Entidades.EntidadesDinamicas.PowerUps.ChampinonVerde;
import Entidades.EntidadesDinamicas.PowerUps.Estrella;
import Entidades.EntidadesDinamicas.PowerUps.FlorDeFuego;
import Entidades.EntidadesDinamicas.PowerUps.Moneda;
import Entidades.EntidadesDinamicas.PowerUps.PowerUp;
import Entidades.EntidadesDinamicas.PowerUps.SuperChampinon;
import Entidades.EntidadesEstaticas.EntidadEstatica;
import Fabricas.Sprite;
import Juego.EntidadJugador;
import Juego.Partida;
import Vistas.Observer;
import java.awt.Rectangle;
import java.util.List;
import Comportamiento.Visitor;

public class Jugador extends EntidadDinamica implements EntidadJugador {

	protected Observer observer;
	protected int posicionX;
	protected float posicionY;
	protected int velocidadX;
	protected float velocidadY;
	protected Partida partida;
	protected boolean enElAire = false;
	protected boolean enElSuelo = false;
	protected EstadosMario estado;
	protected int vidas;
	protected int monedas;
	protected int puntos;

	public Jugador(Sprite sprite, int x, int y, Partida partida) {
		super(sprite, x, y);
		posicionX = x;
		posicionY = y;
		this.partida = partida;
		this.estado = new EstadoMarioNormal(this);
		vidas = 3;
		monedas = 0;
		puntos = 0;
	}

	public interface EstadosMario {
		// boolean matar_si_hay_colision(Enemigo enemigo);
		void consumirEstrella(Estrella estrella);

		void consumirSuperChampinon(SuperChampinon superChampi);

		void consumirChampinonVerde(ChampinonVerde champiVerde);

		void consumirFlorDeFuego(FlorDeFuego flor);

		void consumirMoneda(Moneda moneda);

		void setSpriteMoviendoseADerecha();

		void setSpriteMoviendoseAIzquierda();

		void setSpriteEstaticoDerecha();

		void setSpriteEstaticoIzquierda();

		void setSpriteSaltando();
	}

	public EstadosMario getEstado() {
		return estado;
	}

	public void serAfectadoPowerUp(Estrella estrella) {
		estado.consumirEstrella(estrella);
	}

	public void serAfectadoPowerUp(SuperChampinon superChampi) {
		estado.consumirSuperChampinon(superChampi);
	}

	public void serAfectadoPowerUp(ChampinonVerde champiVerde) {
		estado.consumirChampinonVerde(champiVerde);
	}

	public void serAfectadoPowerUp(FlorDeFuego flor) {
		estado.consumirFlorDeFuego(flor);
	}

	public void serAfectadoPowerUp(Moneda moneda) {
		estado.consumirMoneda(moneda);
	}

	public void registrarObserver(Observer observerJugador) {
		observer = observerJugador;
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

	public void setSprite(Sprite sprite) {
		this.sprite = sprite;
	}

	public Sprite getSprite() {
		return sprite;
	}

	public int getVidas() {
		return vidas;
	}

	public void sumarVida() {
		vidas++;
	}

	public int getMonedas() {
		return monedas;
	}

	public void sumarMoneda() {
		monedas++;
	}

	public void sumarPuntos(int suma) {
		puntos += suma;
	}

	public int getPuntos() {
		return puntos;
	}

	public void restarPuntos(int resta) {
		puntos -= resta;
	}

	public void gravedad() {
		setVelY(velocidadY + 0.5f);
	}

	public void setEnElAire(boolean a) {
		enElAire = a;
	}

	public void setEnElSuelo(boolean s) {
		enElAire = s;
	}

	public boolean getEnElAire() {
		return enElAire;
	}

	public boolean getEnElSuelo() {
		return enElSuelo;
	}

	public Observer getObserver() {
		return observer;
	}

	public void tick() {
		posicionX = (getVelocidadX() + posicionX);
		posicionY = (int) (getVelocidadY() + posicionY);
		this.observer.actualizar();
		partida.detectarColisionesEstaticas();
		partida.detectarColisionesPowerUp();
		// Hasta que no este implementada las colisiones no hay gravedad
		gravedad();
	}

	@Override
	public void setPosX(int pos) {
		posicionX = pos;
	}

	public void setPosY(float pos) {
		posicionY = pos;
	}

	public Rectangle getBounds() {
		return new Rectangle((int) (getPosX() + ancho / 2 - ancho / 4),
				(int) (getPosY() + alto / 2),
				ancho / 2,
				alto / 2);
	}

	public Rectangle getBoundsTop() {
		return new Rectangle(posicionX + 8,
				(int) posicionY,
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
		return new Rectangle(posicionX,
				(int) posicionY + 4,
				4,
				alto - 10);
	}

	public Rectangle getBoundsBottom() {
		return new Rectangle(posicionX + 8,
				(int) posicionY + (alto / 2),
				16,
				alto / 2);
	}

	public void setPartida(Partida partida) {
		this.partida = partida;
	}

	public int getPosicionX() {
		return posicionX;
	}

	public void cambiarEstado(EstadosMario estado) {
		this.estado = estado;
	}

	@Override
	public void setObserver(Observer observerEntidad) {
		observer = observerEntidad;
	}
}