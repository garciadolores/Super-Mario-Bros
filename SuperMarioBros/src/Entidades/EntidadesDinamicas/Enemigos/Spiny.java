package Entidades.EntidadesDinamicas.Enemigos;

import Comportamiento.Visitor;
import java.awt.Rectangle;
import java.util.List;

import Entidades.EntidadesDinamicas.Jugador;
import Entidades.EntidadesEstaticas.EntidadEstatica;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Juego.Partida;
import Vistas.Observer;

public class Spiny extends Enemigo implements Visitor{
	protected Observer observer;
	protected int posicionX;
	protected float posicionY;
	protected AbstractFactory fabrica;
	private boolean tocoSuelo;
	private boolean irDerecha;
	private boolean recienCreado;

	public Spiny(Sprite sprite, int x, int y, Partida partida, AbstractFactory factory) {
		super(sprite, x, y, partida);
		posicionX = x;
		posicionY = y;
		fabrica = factory;
		tocoSuelo = false;
		velocidadX = 0;
		recienCreado = true;
	}

	@Override
	public Sprite getSprite() {
		return new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Enemigos/Spiny.png");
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
		if(tocoSuelo && recienCreado) {
			recienCreado = false;
			setearDireccion();
			if(irDerecha) {
				velocidadX = 1;
			}else {
				velocidadX = -1;
			}
		}
		
		colision();
		
		//Actualziar posicion
		posicionX += velocidadX;
		posicionY += velocidadY;
		
		gravedad();
		

		// Actualizar observadores (UI, etc.)
		observer.actualizar();
	}

	public void setearDireccion() {
		//al contacto con el suelo determina su direccion
		int distanciaAJugador = posicionX - partida.getJugador().getPosX();
		if(distanciaAJugador >= 0) {
			irDerecha = true;
		}else {
			
		}irDerecha = false;

	}
	
	
	public Rectangle getBounds() {
		return new Rectangle(posicionX,(int)posicionY,ancho,alto);
	}
	
	public void colision() {
		List<EntidadEstatica> bloques = partida.getBloques();
		
		for(EntidadEstatica bloque :bloques) {
			if(getBounds().intersects(bloque.getBoundsTop())){
				tocoSuelo = true;
				posicionY = bloque.getPosY()-32;
				velocidadY = 0;
			}
		}
	}

	@Override
	public void cambiarDireccion() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'cambiarDireccion'");
	}

	@Override
	public void setObserver(Observer observerEntidad) {
		observer = observerEntidad;
	}

	@Override
	public void visitar(Jugador jugador) {
		jugador.recibirDanio(this);
	}

	public void visitar(EntidadEstatica bloque) {
		bloque.tocar(this);
	}
}
