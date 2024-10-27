package Entidades.EntidadesDinamicas;

import Entidades.EntidadesDinamicas.Enemigos.BuzzyBeetle;
import Entidades.EntidadesDinamicas.Enemigos.Goomba;
import Entidades.EntidadesDinamicas.Enemigos.KoopaTroopa;
import Entidades.EntidadesDinamicas.Enemigos.Lakitu;
import Entidades.EntidadesDinamicas.Enemigos.PiranhaPlant;
import Entidades.EntidadesDinamicas.Enemigos.Spiny;
import Entidades.EntidadesDinamicas.PowerUps.ChampinonVerde;
import Entidades.EntidadesDinamicas.PowerUps.Estrella;
import Entidades.EntidadesDinamicas.PowerUps.FlorDeFuego;
import Entidades.EntidadesDinamicas.PowerUps.Moneda;
import Entidades.EntidadesDinamicas.PowerUps.SuperChampinon;
import Entidades.EntidadesEstaticas.BloqueDePregunta;
import Entidades.EntidadesEstaticas.BloqueSolido;
import Entidades.EntidadesEstaticas.LadrilloSolido;
import Entidades.EntidadesEstaticas.TuberiaCuerpo;
import Entidades.EntidadesEstaticas.TuberiaTope;
import Entidades.EntidadesEstaticas.Vacio;
import Fabricas.Sprite;
import Juego.EntidadJugador;
import Juego.Partida;
import Vistas.Observer;
import java.awt.Rectangle;
import java.util.Timer;
import java.util.TimerTask;

public class Jugador extends EntidadDinamica implements EntidadJugador {

	protected Observer observer;
	protected int velocidadX;
	protected float velocidadY;
	protected Partida partida;
	protected boolean enElAire = false;
	protected boolean enElSuelo = false;
	protected EstadosMario estadoActual;
	protected EstadosMario estadoAnterior;
	protected int vidas;
	protected int monedas;
	protected int puntos;
	private int posicionInicialX;
    private int posicionInicialY;
    private boolean estaMuerto = false;
    private boolean esInvencible = false;

	public Jugador(Sprite sprite, int x, int y, Partida partida) {
		super(sprite, x, y);
		//posicionX = x;
		//posicionY = y;
		this.partida = partida;
		this.estadoActual = new EstadoMarioNormal(this);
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

		void setSpriteSaltandoIzquierda();
		
		void recibirDanio(Goomba goomba);

		void recibirDanio(KoopaTroopa koopa);

		void recibirDanio(Lakitu lakitu);

		void recibirDanio(PiranhaPlant plant);

		void recibirDanio(Spiny spiny);

		void recibirDanio(BuzzyBeetle buzzyBeetle);

		void golpear(BloqueDePregunta bloqueDePregunta);

		void golpear(BloqueSolido bloque);

		void golpear(LadrilloSolido ladrillo);

		void golpear(TuberiaCuerpo tuberia);

		void golpear(TuberiaTope tuberia);

		void golpear(Vacio vacio);
	}

	public EstadosMario getEstadoActual() {
		return estadoActual;
	}
	
	public EstadosMario getEstadoAnterior() {
		return estadoAnterior;
	}

	public void recibirDanio(Goomba goomba) {
		estadoActual.recibirDanio(goomba);
	}
	
	public void recibirDanio(KoopaTroopa koopa) {
		estadoActual.recibirDanio(koopa);
	}
	
	public void recibirDanio(Lakitu lakitu) {
		estadoActual.recibirDanio(lakitu);
	}
	
	public void recibirDanio(PiranhaPlant plant) {
		estadoActual.recibirDanio(plant);
	}
	
	public void recibirDanio(Spiny spiny) {
		estadoActual.recibirDanio(spiny);
	}
	
	public void recibirDanio(BuzzyBeetle buzzyBeetle) {
		estadoActual.recibirDanio(buzzyBeetle);
	}
	
	public void serAfectadoPowerUp(Estrella estrella) {
		estadoActual.consumirEstrella(estrella);
	}

	public void serAfectadoPowerUp(SuperChampinon superChampi) {
		estadoActual.consumirSuperChampinon(superChampi);
	}

	public void serAfectadoPowerUp(ChampinonVerde champiVerde) {
		estadoActual.consumirChampinonVerde(champiVerde);
	}

	public void serAfectadoPowerUp(FlorDeFuego flor) {
		estadoActual.consumirFlorDeFuego(flor);
	}

	public void serAfectadoPowerUp(Moneda moneda) {
		estadoActual.consumirMoneda(moneda);
	}
	
	public Partida getPartida(){
		return partida;
	}

	public void registrarObserver(Observer observerJugador) {
		observer = observerJugador;
	}

	public int getPosX() {
		return x;
	}

	public float getPosY() {
		return y;
	}
	
	public void cambiarAncho(int a) {
		ancho = a;
	}
	
	public void cambiarAlto(int a) {
		alto = a;
	}

	public int getVelocidadX() {
		return velocidadX;
	}
	@Override
	public float getVelocidadY() {
		return velocidadY;
	}

	public void setVelX(int velX) {
		velocidadX = velX;
	}
	@Override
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

	public void restarVidas(){
		vidas--;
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
		setX(getVelocidadX() + getX());
		setY((int) (getVelocidadY() + getY()));
		
		gravedad();

		this.observer.actualizar();
	}

	
	public void setPosX(int pos) {
		x = pos;
	}
	
	public void setPosY(float pos) {
		y = pos;
	}
	
	public Rectangle getBounds() {
		return new Rectangle((int) (getPosX() + ancho / 2 - ancho / 4),
				(int) (getPosY() + alto / 2),
				ancho / 2,
				alto / 2);
	}

	public Rectangle getBoundsTop() {
		return new Rectangle(getX() + 8,
				(int) getY(),
				ancho / 2,
				alto / 2);
	}

	public Rectangle getBoundsRight() {
		return new Rectangle((int) getPosX() + ancho - 4,
				(int) getPosY() + 4,
				4,
				alto - 12);
	}

	public Rectangle getBoundsLeft() {
		return new Rectangle(getX(),
				(int) getY() + 4,
				4,
				alto - 10);
	}

	public Rectangle getBoundsBottom() {
		return new Rectangle(getX() + 8,
				(int) getY() + (alto / 2),
				16,
				alto / 2);
	}

	public void setPartida(Partida partida) {
		this.partida = partida;
	}
/* 
	@Override
	public void setObserver(Observer observerEntidad) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'setObserver'");
	}

	/* 
	public int getPosicionX() {
		return posicionX;
	}
*/
	public void serInvencible() {
		esInvencible = true;
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
            	esInvencible = false;
            	setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Normal/marioTemporalmenteInvencible.gif"));
            	observer.actualizar();
            }
        }, 3000); 
	}
	
	public void cambiarEstadoActual(EstadosMario est) {
		estadoAnterior = estadoActual;
		estadoActual = est;
	}

	@Override
	public void setObserver(Observer observerEntidad) {
		observer = observerEntidad;
	}

	public void resetearPosicion() {
		if (!esInvencible) {
	        this.x = posicionInicialX;
	        this.y = posicionInicialY;
	        estaMuerto = false;
	        //setVelX(0);
	        //setVelY(0);
		}
    }

    public void morirConRetraso() {
    	if (!esInvencible) {
	        estaMuerto = true;
	        setVelX(0); // Detiene el movimiento
	        setVelY(0);
	
	        // Crear un nuevo Thread para el retraso
	        new Thread(() -> {
	            try {
	                // Pausa para la animación de muerte
	                Thread.sleep(200);
	            } catch (InterruptedException e) {
	                Thread.currentThread().interrupt();
	            }
	        }).start();
    	}
        this.x = posicionInicialX;
        this.y = posicionInicialY;
    }

    public void morir() {
        setVelX(0); // Detiene el movimiento
        setVelY(0);
    }

	public void golpear(BloqueDePregunta bloqueDePregunta){
		estadoActual.golpear(bloqueDePregunta);
	}
	
	public void golpear(BloqueSolido bloque){
		estadoActual.golpear(bloque);
	}

	public void golpear(LadrilloSolido ladrillo){
		estadoActual.golpear(ladrillo);
	}

	public void golpear(TuberiaCuerpo tuberia){
		estadoActual.golpear(tuberia);
	}

	public void golpear(TuberiaTope tuberia){
		estadoActual.golpear(tuberia);
	}

	public void golpear(Vacio vacio){
		estadoActual.golpear(vacio);
	}
}