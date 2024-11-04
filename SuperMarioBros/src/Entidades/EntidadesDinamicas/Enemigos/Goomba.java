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


public class Goomba extends Enemigo implements Visitor{
	protected Observer observer;
	protected int posicionX;
	protected float posicionY;
	protected AbstractFactory fabrica;
	private boolean activo = true;

	public Goomba(Sprite sprite, int x, int y, Partida partida, AbstractFactory factory) {
		super(sprite, x, y, partida);
		posicionX = x;
		posicionY = y;
		velocidadX = -1;
		fabrica = factory;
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
	
	public Sprite getSprite() {
		return new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Enemigos/" + stringSprite());
	}

        @Override
	public Rectangle getBoundsBottom(){
		return new Rectangle(getPosX() + 8,
							(int) getPosY() + (getAlto() / 2),
							getAncho()/2,
							getAlto()-12);
	}

	public void tick() {
		// Mover en base a la velocidad y la dirección
		//cambiarDireccion();
		posicionX += velocidadX;
		posicionY += velocidadY;

		gravedad();
		// Actualizar observadores (UI, etc.)
		observer.actualizar();
	}

	public void cambiarDireccion() {
		int rango = 32;
		int recorrido = Math.abs(posicionInicial - posicionX);

		if (recorrido > rango) {
			velocidadX *= -1; // Cambia la dirección en X cuando colisiona
		}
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
            return "GoombaDerecha.gif";

        } else {
            return "GoombaIzquierda.gif";
        }
    }

}
