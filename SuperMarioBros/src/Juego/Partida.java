package Juego;

import java.util.LinkedList;

import Entidades.EntidadesDinamicas.Jugador;
import Entidades.EntidadesDinamicas.Enemigos.*;
import Entidades.EntidadesDinamicas.PowerUps.*;
import Entidades.EntidadesEstaticas.*;
import Vistas.Observer;
import Vistas.PanelPantallaPartida;

import java.awt.Graphics;

public class Partida {
	protected int numero;
	protected Jugador jugador;
	protected LinkedList<PowerUp> powerUps;
	protected LinkedList<EntidadEstatica> bloques;
	protected LinkedList<Enemigo> enemigos;

	private Enemigo enemigoEncolado;

	public Partida() {
		powerUps = new LinkedList<PowerUp>();
		bloques = new LinkedList<EntidadEstatica>();
		enemigos = new LinkedList<Enemigo>();
	}

	public Jugador getJugador() {
		return jugador;
	}

	public void setPartidaJugador() {
		jugador.setPartida(this);
	}

	public LinkedList<PowerUp> getPowerUps() {
		return powerUps;
	}

	public LinkedList<EntidadEstatica> getBloques() {
		return bloques;
	}

	public LinkedList<Enemigo> getEnemigos() {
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

	// Actualiza el estado del juego en cada ciclo
	public void tick(PanelPantallaPartida panel) {
		// Actualizar el jugador
		jugador.tick();

		// Actualizar los enemigos
		for (Enemigo enemigo : enemigos) {
			enemigo.tick(); // Pasar el panel a tick() de los enemigos
		}

		if(enemigoEncolado != null) {
            agregarEnemigo(enemigoEncolado);
            Observer observerEnemigo =  panel.agregarEntidadesLogicas(enemigoEncolado);
            enemigoEncolado.registrarObserver(observerEnemigo);
            //panel.agregarEntidadesLogicas(enemigoEncolado);
            enemigoEncolado = null;
        }
	}

	public void agregarEnemigoALista(Enemigo enem){
		enemigoEncolado = enem;	
	}

	public void render(Graphics g) {
		jugador.render(g);
	}

	public Partida getPartida() {
		return this;
	}

}
