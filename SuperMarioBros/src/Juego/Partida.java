package Juego;

import java.util.LinkedList;
import java.util.List;

import Entidades.EntidadesDinamicas.Jugador;
import Entidades.EntidadesDinamicas.Enemigos.*;
import Entidades.EntidadesDinamicas.PowerUps.*;
import Entidades.EntidadesEstaticas.*;
import Vistas.ObserverEntidades;
import Vistas.PanelPantallaPartida;


public class Partida {
	protected int numero;
	protected Jugador jugador;
	protected LinkedList<PowerUp> powerUps;
	protected LinkedList<EntidadEstatica> bloques;
	protected LinkedList<Enemigo> enemigos;
	
	private Enemigo enemigoEncolado = null;
	private EntidadEstatica bloqueARemover = null;
	protected PanelPantallaPartida panel;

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
		this.panel = panel;
		// Actualizar el jugador
		jugador.tick();
		
		

		// Actualizar los enemigos
		for (Enemigo enemigo : enemigos) {
			enemigo.tick(); // Pasar el panel a tick() de los enemigos
		}
		if(enemigoEncolado != null) {
			agregarEnemigo(enemigoEncolado);
			enemigoEncolado.registrarObserver(new ObserverEntidades(enemigoEncolado));
			enemigoEncolado = null;
		}

		if(bloqueARemover != null){
			getBloques().remove(bloqueARemover);
			bloqueARemover = null;
		}


		//Chequeo de colisiones
		detectarColisionesEstaticas();
		detectarColisionesPowerUp();
		detectarColisionesEnemigos();
		

	}
	
	public synchronized void detectarColisionesEstaticas() {
	//List<EntidadEstatica> bloques = this.getBloques();

	for (EntidadEstatica bloque : bloques) {

		if (jugador.getBoundsBottom().intersects(bloque.getBounds())) {
			jugador.setVelY(0);
			jugador.setPosY((int)bloque.getPosY() - jugador.alto);
			
			jugador.setEnElAire(false);
		}

		if (jugador.getBoundsTop().intersects(bloque.getBounds())) {
			jugador.setPosY(bloque.getPosY() + jugador.alto);
			jugador.setVelY(0);
		}

		if (jugador.getBoundsRight().intersects(bloque.getBounds())) {
			jugador.setPosX(bloque.getPosX() - jugador.alto);
		}

		if (jugador.getBoundsLeft().intersects(bloque.getBounds())) {
			jugador.setPosX(bloque.getPosX() + jugador.alto);
		}
		
	}
	}
	
	public synchronized void detectarColisionesPowerUp() {
		//List<PowerUp> powerUps = this.getPowerUps();

		for (PowerUp power : powerUps) {
			if (jugador.getBounds().intersects(power.getBounds())) {
				power.visitar(jugador);
				panel.eliminarObserver((ObserverEntidades) power.getObserver());
				powerUps.remove(power);
				panel.actualizarPuntos();
				panel.actualizarVidas();
			}
		}
	}

	public synchronized void detectarColisionesEnemigos(){
		//List<Enemigo> enemigos = this.getEnemigos();

		for (Enemigo enemigo : enemigos){

			


			if (jugador.getBoundsRight().intersects(enemigo.getBoundsLeft())){
				//Mario muere
			}

			if (jugador.getBoundsLeft().intersects(enemigo.getBoundsRight())){
				//Mario muere
			}

			if (jugador.getBoundsTop().intersects(enemigo.getBoundsBottom())){
				//Mario muere
			}

			if (jugador.getBoundsBottom().intersects(enemigo.getBoundsTop())){
				//Muere el enemigo
			}
		}
	}
	
	public void agregarEnemigoALista(Enemigo enem) {
		enemigoEncolado = enem;
		
	}

	private void bloqueAEliminar(EntidadEstatica bloque){
		bloqueARemover = bloque;
	}

	/*public synchronized void detectarColisionesEnemigosBloques(){
		//List<Enemigo> enemigos = this.getEnemigos();
		//List<EntidadEstatica> bloques = this.getBloques();

		for(Enemigo enemigo : enemigos){
			for (EntidadEstatica bloque : bloques){
				if (enemigo.getBoundsRight().intersects(bloque.getBoundsLeft())){
					//enemigo.setPosX(bloque.getPosX() - enemigo.ancho);
					enemigo.cambiarDireccion();
				}

				if (enemigo.getBoundsLeft().intersects(bloque.getBoundsRight())){
					//enemigo.setPosX(bloque.getPosX() + enemigo.ancho);
					enemigo.cambiarDireccion();
				}

				if (enemigo.getBoundsBottom().intersects(bloque.getBoundsTop())){
					enemigo.setPosY(bloque.getPosY() - enemigo.alto);
					enemigo.setVelY(0);
				}
			}
		}
	}*/

	public synchronized void detectarColisionesEnemigos(){
		//List<Enemigo> enemigos = this.getEnemigos();

		for (Enemigo enemigo : enemigos){

			


			if (jugador.getBoundsRight().intersects(enemigo.getBoundsLeft())){
				//Mario muere
			}

			if (jugador.getBoundsLeft().intersects(enemigo.getBoundsRight())){
				//Mario muere
			}

			if (jugador.getBoundsTop().intersects(enemigo.getBoundsBottom())){
				//Mario muere
			}

			if (jugador.getBoundsBottom().intersects(enemigo.getBoundsTop())){
				//Muere el enemigo
			}
		}
	}
	
	public void agregarEnemigoALista(Enemigo enem) {
		enemigoEncolado = enem;
		
	}

	private void bloqueAEliminar(EntidadEstatica bloque){
		bloqueARemover = bloque;
	}

	/*public synchronized void detectarColisionesEnemigosBloques(){
		//List<Enemigo> enemigos = this.getEnemigos();
		//List<EntidadEstatica> bloques = this.getBloques();

		for(Enemigo enemigo : enemigos){
			for (EntidadEstatica bloque : bloques){
				if (enemigo.getBoundsRight().intersects(bloque.getBoundsLeft())){
					//enemigo.setPosX(bloque.getPosX() - enemigo.ancho);
					enemigo.cambiarDireccion();
				}

				if (enemigo.getBoundsLeft().intersects(bloque.getBoundsRight())){
					//enemigo.setPosX(bloque.getPosX() + enemigo.ancho);
					enemigo.cambiarDireccion();
				}

				if (enemigo.getBoundsBottom().intersects(bloque.getBoundsTop())){
					enemigo.setPosY(bloque.getPosY() - enemigo.alto);
					enemigo.setVelY(0);
				}
			}
		}
	}*/

}
