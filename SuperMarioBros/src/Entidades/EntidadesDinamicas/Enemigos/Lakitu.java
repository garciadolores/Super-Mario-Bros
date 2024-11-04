package Entidades.EntidadesDinamicas.Enemigos;

import Entidades.EntidadesDinamicas.BolaDeFuego;
import Entidades.EntidadesDinamicas.Jugador;
import Entidades.EntidadesEstaticas.EntidadEstatica;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Juego.Partida;
import Vistas.Observer;

public class Lakitu extends Enemigo {
	protected Observer observer;
	protected int posicionX;
	protected float posicionY;
	protected AbstractFactory fabrica;
	private boolean enRango;
	private int contador = 0;
	protected boolean activo = true;

	public Lakitu(Sprite sprite, int x, int y, Partida partida, AbstractFactory factory) {
		super(sprite, x, y, partida);
		posicionX = x;
		posicionY = y;
		fabrica = factory;
		velocidadX=-4;
		enRango = false;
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
		//controla si esta en el rango del jugador
		entraEnRango();
		
		if(enRango) {
			//cambia el comportamiento 
			cambiarMovimiento();
			
			//corrige moviemiento en los margenes
			if(posicionX < partida.getJugador().getPosX() - 200 - 32) {
				posicionX = partida.getJugador().getPosX() - 200 - 32;
			}else if(posicionX > partida.getJugador().getPosX() + 200 - 32) {
				posicionX = partida.getJugador().getPosX() + 200 - 32;				
			}
			
			//modificacion de velocidad respecto a la del jugador
			//permite una posicion predecible
			posicionX += velocidadX + (partida.getJugador().getVelocidadX() * 0.5f);
			
			//permite un bucle el el cual se aparece un spiny
			if(contador < 500 ) {
				contador++;
			}else if(partida.getSpinys().size() < 4){
				//reinicia el contador, genera un spiny
				contador = 0;
				Spiny nuevoSpiny = new Spiny(new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Enemigos/Spiny.gif"), posicionX, (int)posicionY+20, partida, fabrica);
				//partida.getPanel().agregarEntidadesLogicas(nuevoSpiny);
				//nuevoSpiny.registrarObserver(getObserver());
				partida.agregarEnemigoALista(nuevoSpiny);
			}
			
		}else {
			//movimiento dado para cuando no esta en el rango
			posicionX += velocidadX;
		}
		
		this.observer.actualizar();
	}
	
	public void cambiarMovimiento() {
		
		int rango = 200;
		int posJugador = partida.getJugador().getPosX();
		
		int recorrido = Math.abs(posJugador - posicionX - ancho);
		

		if (recorrido >= rango) {
			velocidadX *= -1; // Cambia la dirección en X cuando colisiona
		}
	}
	
	
	
	private void entraEnRango() {
		
		if(posicionX < partida.getJugador().getPosX()) {
			enRango = true;
		}
		
	} 

	@Override
	public void cambiarDireccion() {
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
}