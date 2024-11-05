package Juego;

import java.util.LinkedList;
import java.util.List;

import javax.swing.JViewport;

import Comportamiento.Musica;
import Comportamiento.Temporizador;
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
	protected LinkedList<Spiny> spinys;
	private Spiny spinyEncolado = null;
	private Enemigo enemigoEliminado = null;
	private Spiny spinyEliminado = null;
	private BolaDeFuego bolaEliminada = null;
	private LadrilloSolido bloqueARemover = null;
	private Temporizador temp;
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
		bolas = new LinkedList<BolaDeFuego>();
		spinys = new LinkedList<Spiny>();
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

		for (Spiny spiny : spinys) {
			panel.eliminarObserver((ObserverEntidades) spiny.getObserver());
		}
		
		for (PowerUp power : powerUps) {
			panel.eliminarObserver((ObserverEntidades) power.getObserver());
		}
		
		for (EntidadEstatica bloque : bloques) {
			panel.eliminarObserver((ObserverEntidades) bloque.getObserver());
		}
	}
	
	public void setTemporizador(Temporizador temporizador) {
		temp = temporizador;
	}
	
	public Temporizador getTemporizador() {
		return temp;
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

	public LinkedList<Spiny> getSpinys() {
		return spinys;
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

	public void agregarSpiny(Spiny spiny) {
		ObserverEntidades observer = new ObserverEntidades(spiny);
		spiny.setObserver(observer);
		spinys.addLast(spiny);
		observer.setVisible(true);

		panel.getPanelPantallaPartida().add((ObserverEntidades)spiny.getObserver(), 0);
		panel.revalidate();
		panel.repaint();
	}

	public void agregarBola(BolaDeFuego bola){		
		ObserverEntidades observer = new ObserverEntidades(bola);
		bola.setObserver(observer);
		bolas.add(bola);
		observer.setVisible(true);

		panel.getPanelPantallaPartida().add(observer,0);
	}

	private void ajustarBola(BolaDeFuego bola) {
		int offSet;
		int offSetPantalla = (int)panel.getPanelPantallaPartida().getHorizontalScrollBar().getValue();
		/*if(bola.getPosXInicial() > offSetPantalla){
			offSet = bola.getPosX();
		}else{
			offSet = bola.getPosXInicial() - bola.getPosX();
		}*/
		//
		//int offsetX = offSet - offSetPantalla;

		((ObserverEntidades) bola.getObserver()).setLocation(bola.getPosX() - offSetPantalla, (int) bola.getPosY());
		
		if(bola.getX() < offSetPantalla || bola.getPosX() >  offSetPantalla + panel.getWidth()){
			bolaAEliminar(bola);
		}
	}

	private void ajustarSpiny(Spiny spiny) {
		int offSet;
		int offSetPantalla = (int)panel.getPanelPantallaPartida().getHorizontalScrollBar().getValue();

		/*if(spiny.getPosXInicial() > offSetPantalla){
			offSet = spiny.getPosX();
		}else{
			offSet = spiny.getPosXInicial() - spiny.getPosX();
		}*/
		((ObserverEntidades)spiny.getObserver()).setLocation( spiny.getPosX() - offSetPantalla , (int)spiny.getPosY());
		
	}

	public int cantBolasActivas(){
		return bolas.size();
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

			for (Spiny spiny : spinys) {
				
				spiny.tick();
				ajustarSpiny(spiny);
			}
	
		for(PowerUp pwrUp : powerUps){
			pwrUp.tick();
		}

		for(BolaDeFuego bola : bolas){
			bola.tick();
			ajustarBola(bola);
		}


		if (spinyEncolado != null) {
			agregarSpiny(spinyEncolado);
			/*ObserverEntidades observerEntidades = new ObserverEntidades(spinyEncolado);
			spinyEncolado.setObserver(observerEntidades);
			observerEntidades.setVisible(true);
			panel.agregarEntidadesLogicas(spinyEncolado);
	
			// con esta linea de codigo aparece el spini
			panel.add(observerEntidades, 1);
			///////////////////////////////////////////*/
			spinyEncolado = null;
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
			panel.revalidate();
		}

	}
	
	public void limpiarEntidades() {
		eliminarEntidades();
		enemigos.clear();
		bloques.clear();
		powerUps.clear();
		spinys.clear();
	}

	public synchronized void detectarColisionesEstaticas() {

		for (EntidadEstatica bloque : bloques) {
			bloque.visitar(jugador);
			
			if(!bolas.isEmpty()){
				for(BolaDeFuego bola : bolas){
					bloque.visitar(bola);

					/*if(bola.getBounds().intersects(bloque.getBounds())){
						bola.setVelY(-4);
					}
					if(bola.getBoundsLateral().intersects(bloque.getBounds())){
						bolaEliminada = bola;
					}*/					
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
			
				for(BolaDeFuego bola : bolas){
					if(bola.getBounds().intersects(enemigo.getBounds())){
						enemigo.visitar(bola);
						enemigoEliminado = enemigo;
						bolaEliminada = bola;
					}
				}
		}

		for(Spiny spiny : spinys){
			if(jugador.getBounds().intersects(spiny.getBounds()))
				spiny.visitar(jugador);
				panel.actualizarPuntos();
				panel.actualizarVidas();

				for(BolaDeFuego bola : bolas){
					if(bola.getBounds().intersects(spiny.getBounds())){
						enemigoAEliminar(spiny);
						bola.recibirDanio(spiny);
						spinyEliminado = spiny;
						bolaEliminada = bola;
					}
				}
		}

		if(enemigoEliminado != null) {
			enemigos.remove(enemigoEliminado);
			enemigoEliminado = null;
		}
		if(spinyEliminado != null) {
			spinys.remove(spinyEliminado);
			spinyEliminado = null;
		}
	}

	public void powerUpAEliminar(PowerUp powerUp) {
		powUpRemover = powerUp;
	}

	public void agregarEnemigoALista(Spiny spiny) {
		spinyEncolado = spiny;
	}

	public void bolaAEliminar(BolaDeFuego bola){
		bolaEliminada = bola;
	}

	public synchronized void detectarColisionesEnemigosBloques() {

		for (Enemigo enemigo : enemigos) {
			for (EntidadEstatica bloque : bloques) {
				enemigo.visitar(bloque);
			}
		}
		for (Spiny spiny : spinys) {
			for (EntidadEstatica bloque : bloques) {
				spiny.visitar(bloque);
			}
		}
	}

	public void bloqueAEliminar(LadrilloSolido bloque) {
		bloqueARemover = bloque;
	}
	
	public void enemigoAEliminar(Enemigo enem) {
		enemigoEliminado = enem;
		
	}
}
