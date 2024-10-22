package Juego;

import java.util.LinkedList;

import Entidades.EntidadesDinamicas.Jugador;
import Entidades.EntidadesDinamicas.Enemigos.*;
import Entidades.EntidadesDinamicas.PowerUps.*;
import Entidades.EntidadesEstaticas.*;
import java.awt.Graphics;


public class Partida {
	protected int numero;
	protected Jugador jugador;
	protected LinkedList<PowerUp> powerUps;
	protected LinkedList<EntidadEstatica> bloques;
	protected LinkedList<Enemigo> enemigos;
	
	
	public Partida() {
		powerUps = new LinkedList<PowerUp>();
		bloques = new LinkedList<EntidadEstatica>();
		enemigos = new LinkedList<Enemigo>();
	}
	
	public Jugador getJugador() {
		return jugador;
	}

	public void setPartidaJugador(){
		jugador.setPartida(this);
	}
	
	public LinkedList<PowerUp> getPowerUps(){
		return powerUps;
	}
	
	public LinkedList<EntidadEstatica> getBloques(){
		return bloques;
	}
	
	public LinkedList<Enemigo> getEnemigos(){
		return enemigos;
	}
	
	public void agregarJugador(Jugador jugador) {
		this.jugador = jugador;
	}
	
	public void agregarBloque(EntidadEstatica bloque) {
		bloques.addLast(bloque);
	}
	
	public void agregarPowerUp(PowerUp powerUp) {
		powerUps.addLast(powerUp);
	}
	
	public void agregarEnemigo(Enemigo enemigo) {
		enemigos.addLast(enemigo);
	}
	
	public void tick() {
		jugador.tick();
	}

	public void render(Graphics g){
		jugador.render(g);
	}
	
	public Partida getPartida() {
		return this;
	}
}
