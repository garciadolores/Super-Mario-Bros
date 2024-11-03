package Juego;

import java.util.LinkedList;
import java.util.List;

import Comportamiento.Musica;
import Entidades.EntidadesDinamicas.Jugador;
import Entidades.EntidadesDinamicas.Enemigos.*;
import Entidades.EntidadesDinamicas.PowerUps.*;
import Entidades.EntidadesEstaticas.*;
import Fabricas.AbstractFactory;
import Vistas.ControladorVistas;
import Vistas.Observer;
import Vistas.ObserverEntidades;
import Vistas.ObserverGrafico;
import Vistas.PanelPantallaPartida;

public class Partida {
	protected int numero;
	protected Jugador jugador;
	protected LinkedList<PowerUp> powerUps;
	protected LinkedList<EntidadEstatica> bloques;
	protected LinkedList<Enemigo> enemigos;
	private Enemigo enemigoEncolado = null;
	private Enemigo enemigoEliminado = null;
	private EntidadEstatica bloqueARemover = null;
	private PowerUp powUpRemover = null;
	protected PanelPantallaPartida panel;
	protected AbstractFactory fabrica;
	protected ControladorVistas controladorVistas;
	protected Juego juego;
	protected Musica musica;
	protected boolean mover;

	public Partida() {
		powerUps = new LinkedList<PowerUp>();
		bloques = new LinkedList<EntidadEstatica>();
		enemigos = new LinkedList<Enemigo>();
	}
	
	public void setPanelPantallaPartida(PanelPantallaPartida panel) {
		this.panel = panel;
	}

	public void notificarPowerUpLiberado(BloqueDePregunta bloque) {
		PowerUp powerUp = fabrica.crearSuperChampinon(bloque.getPosX(), (int) bloque.getPosY() - 32, this);
		agregarPowerUp(powerUp);
		controladorVistas.mostrarPowerUp(powerUp); // Controlador maneja la visualización
	}

	public AbstractFactory getFabrica() {
		return fabrica;
	}
	
	public void eliminarEntidades() {
		for (Enemigo enemigo: enemigos) {
			panel.eliminarObserver((ObserverEntidades) enemigo.getObserver());
		}
		
		for (PowerUp power : powerUps) {
			panel.eliminarObserver((ObserverEntidades) power.getObserver());
		}
		
		for (EntidadEstatica bloque : bloques) {
			panel.eliminarObserver((ObserverEntidades) bloque.getObserver());
		}
	}
	
	public void setFabrica(AbstractFactory factory) {
		fabrica = factory;
	}
	
	public void setMusica(Musica musica) {
		this.musica = musica;
	}
	
	public Musica getMusica() {
		return musica;
	}
	
	public void setJuego(Juego juego) {
		this.juego = juego;
	}

	public Juego getJuego() {
		return juego;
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

	public PanelPantallaPartida getPanel() {
		return panel;
	}
	
	public void setMover(boolean valor) {
		mover = valor;
	}
	
	public boolean sePuedeMover() {
		return mover;
	}

	// Actualiza el estado del juego en cada ciclo
	public void tick(PanelPantallaPartida panel) {
		this.panel = panel;
		
		if (mover == true) {	
			jugador.tick();
	
			// Actualizar los enemigos
			for (Enemigo enemigo : enemigos) {
				enemigo.tick(); // Pasar el panel a tick() de los enemigos
			}
			if (enemigoEncolado != null) {
				agregarEnemigo(enemigoEncolado);
				ObserverEntidades observerEntidades = new ObserverEntidades(enemigoEncolado);
				enemigoEncolado.setObserver(observerEntidades);
				observerEntidades.setVisible(true);
				panel.agregarEntidadesLogicas(enemigoEncolado);
				// con esta linea de codigo aparece el spini
				panel.add(observerEntidades, 1);
				///////////////////////////////////////////
				enemigoEncolado = null;
			}
	
			if (bloqueARemover != null) {
				getBloques().remove(bloqueARemover);
				bloqueARemover = null;
			}
	
			// Chequeo de colisiones
			detectarColisionesEstaticas();
			detectarColisionesPowerUp();
			detectarColisionesEnemigos();
			detectarColisionesEnemigosBloques();
	
			panel.actualizarPuntos();
		}

	}
	
	public void limpiarEntidades() {
		eliminarEntidades();
		enemigos.clear();
		bloques.clear();
		powerUps.clear();
	}

	public synchronized void detectarColisionesEstaticas() {

		for (EntidadEstatica bloque : bloques) {
			bloque.visitar(jugador);
		}
	}

	public synchronized void detectarColisionesPowerUp() {
		List<PowerUp> powerUps = this.getPowerUps();

		for (PowerUp power : powerUps) {
			if (jugador.getBounds().intersects(power.getBounds())) {
				powUpRemover = power;
				power.visitar(jugador);
				panel.eliminarObserver((ObserverEntidades) power.getObserver());
				panel.actualizarPuntos();
				panel.actualizarVidas();
				panel.actualizarMonedas();
			}
		}

		if (powUpRemover != null) {
			powerUps.remove(powUpRemover);
			powUpRemover = null;
		}
	}

	public synchronized void detectarColisionesEnemigos() {
		for (Enemigo enemigo : enemigos) {
			if (jugador.getBounds().intersects(enemigo.getBounds()))
				enemigo.visitar(jugador);
				panel.actualizarPuntos();
				panel.actualizarVidas();
		}

		if (enemigoEliminado != null) {
			enemigos.remove(enemigoEliminado);
			enemigoEliminado = null;

		}
	}

	public synchronized void detectarColisionesEnemigosBloques() {

		for (Enemigo enemigo : enemigos) {
			for (EntidadEstatica bloque : bloques) {
				enemigo.visitar(bloque);
			}
		}
	}

	public void powerUpAEliminar(PowerUp powerUp) {
		powUpRemover = powerUp;
	}

	public void agregarEnemigoALista(Enemigo enem) {
		enemigoEncolado = enem;
	}

	public void bloqueAEliminar(EntidadEstatica bloque) {
		bloqueARemover = bloque;
	}

	public void enemigoAEliminar(Enemigo enem) {
		enemigoEliminado = enem;

	}
}
