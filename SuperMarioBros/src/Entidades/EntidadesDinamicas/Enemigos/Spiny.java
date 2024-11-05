package Entidades.EntidadesDinamicas.Enemigos;

import Comportamiento.Visitor;
import Entidades.EntidadesDinamicas.BolaDeFuego;
import Entidades.EntidadesDinamicas.Jugador;
import Entidades.EntidadesEstaticas.EntidadEstatica;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Juego.Partida;
import Vistas.Observer;
import Vistas.ObserverEntidades;

import java.awt.Rectangle;
import java.util.List;

public class Spiny extends Enemigo implements Visitor{
	protected Observer observer;
	protected int posicionX;
	protected float posicionY;
	protected AbstractFactory fabrica;
	private boolean tocoSuelo;
	private boolean irDerecha;
	private boolean recienCreado;
	private boolean activo = true;
	private int posicionXInicial;

	public Spiny(Sprite sprite, int x, int y, Partida partida, AbstractFactory factory) {
		super(sprite, x, y, partida);
		posicionX = x;
		posicionY = y;
		fabrica = factory;
		tocoSuelo = false;
		velocidadX = 0;
		posicionXInicial = x;
		recienCreado = true;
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

	public int getPosXInicial() {
		return posicionXInicial;
	}
	
	public Sprite getSprite() {
		return new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Enemigos/" + stringSprite());
	}

	public void setearDireccion() {
		//al contacto con el suelo determina su direccion
		int distanciaAJugador = posicionX - partida.getJugador().getPosX();
		if(distanciaAJugador <= 0) {
			irDerecha = true;
		}else {
			irDerecha = false;
		}

	}

	public Rectangle getBounds() {
		return new Rectangle(posicionX,(int)posicionY,ancho,alto);
	}
	
	public void colision() {
		List<EntidadEstatica> bloques = partida.getBloques();
		
		for(EntidadEstatica bloque :bloques) {
			if(getBoundsBottom().intersects(bloque.getBoundsTop())){
				tocoSuelo = true;
				posicionY = bloque.getPosY()-32;
				velocidadY = 0;
			}
		}
	}

	public void registrarObserver(Observer observerEntidad) {
		observer = observerEntidad;
	}

	public Observer getObserver() {
		return observer;
	}
	
	public void tick() {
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

		posicionX += velocidadX;
		posicionY += velocidadY;
		gravedad();
		

		// Actualizar observadores (UI, etc.)
		//observer.actualizar();
		
	}

	@Override
	public void cambiarDireccion() {
		int rango = 32;
		int recorrido = Math.abs(posicionInicial - posicionX);
		if (recorrido > rango) {
			velocidadX *= -1; // Cambia la dirección en X cuando colisiona
		}
	}

	@Override
	public void setObserver(Observer observerEntidad) {
		observer=observerEntidad;
	}

	@Override
	public void visitar(Jugador jugador) {
		jugador.recibirDanio(this);
	}

	public void visitar(EntidadEstatica bloque) {
		bloque.tocar(this);
	}

	public void visitar(BolaDeFuego bola){
		bola.recibirDanio(this);
	}
	
    public String stringSprite() {
        if (this.velocidadX == 1) {
            return "SpinyDerecha.gif";

        } else {
            return "SpinyIzquierda.gif";
        }
    }
}
