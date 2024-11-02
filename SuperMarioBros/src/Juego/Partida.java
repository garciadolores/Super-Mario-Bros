package Juego;

import java.util.LinkedList;
import java.util.List;

import Entidades.EntidadesDinamicas.BolaDeFuego;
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
	protected LinkedList<BolaDeFuego> bolas;
	private Enemigo enemigoEncolado = null;
	private Enemigo enemigoEliminado = null;
	private BolaDeFuego bolaEliminada = null;
	private LadrilloSolido bloqueARemover = null;
	private PowerUp powUpRemover = null;
	protected PanelPantallaPartida panel;
	protected AbstractFactory fabrica;
	protected ControladorVistas controladorVistas;

	public Partida() {
		powerUps = new LinkedList<PowerUp>();
		bloques = new LinkedList<EntidadEstatica>();
		enemigos = new LinkedList<Enemigo>();
		bolas = new LinkedList<BolaDeFuego>();
	}

	public void notificarPowerUpLiberado(BloqueDePregunta bloque) {
		PowerUp powerUp = fabrica.crearSuperChampinon(bloque.getPosX(), (int) bloque.getPosY() - 32, this);
		agregarPowerUp(powerUp);
		controladorVistas.mostrarPowerUp(powerUp); // Controlador maneja la visualización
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

	public PanelPantallaPartida getPanel(){
		return panel;
	}

	// Actualiza el estado del juego en cada ciclo
	public void tick(PanelPantallaPartida panel) {
		this.panel = panel;
		// Actualizar el jugador
		jugador.tick();

		// Actualizar los enemigos
		for (Enemigo enemigo : enemigos) {
			enemigo.tick(); // Pasar el panel a tick() de los enemigos
		}

		for(PowerUp pwrUp : powerUps){
			pwrUp.tick();
		}

		for(BolaDeFuego bola : bolas){
			bola.tick();
		}

		if (enemigoEncolado != null) {
			agregarEnemigo(enemigoEncolado);
			ObserverEntidades observerEntidades = new ObserverEntidades(enemigoEncolado);
			enemigoEncolado.setObserver(observerEntidades);
			observerEntidades.setVisible(true);
			panel.agregarEntidadesLogicas(enemigoEncolado);
			//con esta linea de codigo aparece el spini
			panel.add(observerEntidades,0);
			///////////////////////////////////////////
			enemigoEncolado = null;
		}

		if (bloqueARemover != null) {
			getBloques().remove(bloqueARemover);
			panel.getPanelPartida().repaint();
			panel.eliminarObserver((ObserverEntidades)bloqueARemover.getObserver());
			
			bloqueARemover = null;
		}

		if(bolaEliminada != null){
			bolas.remove(bolaEliminada);
			panel.eliminarObserver((ObserverEntidades)bolaEliminada.getObserver());		
			bolaEliminada = null;
		}

		// Chequeo de colisiones
		detectarColisionesEstaticas();
		detectarColisionesPowerUp();
		detectarColisionesEnemigos();
		detectarColisionesEnemigosBloques();
		
		panel.actualizarPuntos();

	}

	public synchronized void detectarColisionesEstaticas() {

		for (EntidadEstatica bloque : bloques) {
			bloque.visitar(jugador);
			
			if(!bolas.isEmpty()){
				for(BolaDeFuego bola : bolas){
					if(bola.getBounds().intersects(bloque.getBounds())){
						bola.setVelY(-4);
					}
					if(bola.getBoundsLateral().intersects(bloque.getBounds())){
						bolaEliminada = bola;
					}					
				}
			}
		}
		/*if(bolaEliminada != null){
			bolas.remove(bolaEliminada);
			panel.eliminarObserver((ObserverEntidades)bolaEliminada.getObserver());		
			bolaEliminada = null;
		}*/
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
			if (jugador.getBounds().intersects(enemigo.getBounds()))
				enemigo.visitar(jugador);
		}

		if(enemigoEliminado != null) {
			enemigos.remove(enemigoEliminado);
			enemigoEliminado = null;
			
		}
	}

	public void powerUpAEliminar(PowerUp powerUp) {
		powUpRemover = powerUp;
	}

	public void agregarEnemigoALista(Enemigo enem) {
		enemigoEncolado = enem;
	}

	public void bloqueAEliminar(LadrilloSolido bloque) {
		bloqueARemover = bloque;
	}
	
	public void enemigoAEliminar(Enemigo enem) {
		enemigoEliminado = enem;
		
	}
	
	public void agregarEnemigoAEliminar(Enemigo enem) {
		List<Enemigo> enemigosAEliminar = new LinkedList<>();
		enemigosAEliminar.add(enem);
		enemigos.remove(enem);
	}

	public void agregarBola(BolaDeFuego bola){		
		ObserverEntidades observer = new ObserverEntidades(bola);
		bola.setObserver(observer);
		bolas.add(bola);
		observer.setVisible(true);

		//Controlar desde panel partida!!!
		panel.agregarEntidadesLogicasPanelPartida(bola);
		panel.add(observer,0);
		panel.revalidate();
	}

	public void eliminarBola(BolaDeFuego bola){
		bolas.remove(bola);
	}
	
	public void bolaAEliminar(BolaDeFuego bola){
		bolaEliminada = bola;
	}

	public int cantBolasActivas(){
		return bolas.size();
	}


	public synchronized void detectarColisionesEnemigosBloques() {

		for (Enemigo enemigo : enemigos) {
			for (EntidadEstatica bloque : bloques) {
				enemigo.visitar(bloque);
			}
		}
	}
}
