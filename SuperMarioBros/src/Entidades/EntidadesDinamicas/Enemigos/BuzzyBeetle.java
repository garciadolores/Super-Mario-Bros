package Entidades.EntidadesDinamicas.Enemigos;

import Comportamiento.Visitor;
import Entidades.EntidadesDinamicas.BolaDeFuego;
import Entidades.EntidadesDinamicas.Jugador;
import Entidades.EntidadesEstaticas.EntidadEstatica;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Juego.Partida;
import Vistas.Observer;
import java.awt.Rectangle;

public class BuzzyBeetle extends Enemigo implements Visitor{
	protected Observer observer;
	protected int posicionX;
	protected float posicionY;
	protected AbstractFactory fabrica;
	protected boolean activo = true;

	public BuzzyBeetle(Sprite sprite, int x, int y, Partida partida, AbstractFactory factory) {
		super(sprite, x, y, partida);
		posicionX = x;
		posicionY = y;
		fabrica = factory;
	}
	
	public Sprite getSprite() {
		return new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Enemigos/" + stringSprite());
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

	public void registrarObserver(Observer observerEntidad) {
		observer = observerEntidad;
	}

	public Observer getObserver() {
		return observer;
	}
	
	public void tick() {
		// Mover en base a la velocidad y la dirección
		//cambiarDireccion();
		posicionX += velocidadX;
		posicionY += velocidadY;
		gravedad();

		// Actualizar observadores (UI, etc.)
		this.observer.actualizar();
	}

    public String stringSprite() {
        if (this.velocidadX == 1) {
            return "BuzzyBeetleDerecha.gif";

        } else {
            return "BuzzyBeetleIzquierda.gif";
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

	@Override
	public void visitar(EntidadEstatica bloque) {
		bloque.tocar(this);
	}

	public void visitar(BolaDeFuego bola){
		bola.recibirDanio(this);
	}
}
