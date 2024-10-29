package Entidades.EntidadesDinamicas.Enemigos;

import Comportamiento.Visitor;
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

	@Override
	public Sprite getSprite() {
		return new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Enemigos/BuzzyBeetle.png");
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

    @Override
    public Rectangle getBounds() {
        throw new UnsupportedOperationException("Not supported yet.");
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

	/*public void cambiarDireccion() {
		int rango = 32;
		int recorrido = Math.abs(posicionInicial - posicionX);

		if (recorrido > rango) {
			velocidadX *= -1; // Cambia la dirección en X cuando colisiona
		}

	}*/

	@Override
	public void setObserver(Observer observerEntidad) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'setObserver'");
	}

    @Override
    public void visitar(Jugador jugador) {
        jugador.recibirDanio(this);
    }

	@Override
	public void visitar(EntidadEstatica bloque) {
		bloque.tocar(this);
	}
}
