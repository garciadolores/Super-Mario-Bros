package Entidades.EntidadesDinamicas.Enemigos;

import java.awt.Rectangle;
import java.util.List;

import Entidades.EntidadesEstaticas.EntidadEstatica;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Vistas.Observer;
import Juego.Partida;

public class Spiny extends Enemigo {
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

        //ver despues
        //gravedad();

        if(velocidadY > 3){
            velocidadY = 3;
        }

        //Actualziar posicion
        posicionX += velocidadX;
        posicionY += velocidadY;

        colision();

        System.out.println("Spiny: "+posicionX+", "+posicionY+", VelocidadY:"+velocidadY);
        // Actualizar observadores (UI, etc.)
        observer.actualizar();
    }

	public void setearDireccion() {
		//al contacto con el suelo determina su direccion
		int distanciaAJugador = posicionX - partida.getJugador().getPosX();
		if(distanciaAJugador >= 0) {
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
			if(getBounds().intersects(bloque.getBoundsTop())){
				tocoSuelo = true;
				posicionY = bloque.getPosY()-32;
				velocidadY = 0;
				System.out.println("hubo colison");
			}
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
		observer=observerEntidad;
	}

	@Override
	public void cambiarDireccion() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'cambiarDireccion'");
	}
}
