package Juego;

import java.awt.EventQueue;
import java.util.List;
import Comportamiento.GeneradorNivel;
import Entidades.EntidadesDinamicas.Jugador;
import Fabricas.AbstractFactory;
import Fabricas.MarioFactory;
import Vistas.ControladorEntreJuegoVista;
import Vistas.ControladorVistas;
import Vistas.Observer;
import Vistas.ObserverJugador;

public class Juego {

	protected ControladorEntreJuegoVista controladorVistas;
	protected GeneradorNivel generadorNivel;
	protected MarioFactory fabrica;
	protected Partida partidaActual;
	protected ObserverJugador observerJ;
	protected int numeroNivelActual = 1;

	public Juego() {
		fabrica = new MarioFactory();
		generadorNivel = new GeneradorNivel(fabrica, numeroNivelActual);
	}

	public GeneradorNivel getGeneradorNivel() {
		return generadorNivel;
	}

	// Operaciones para launcher

	public void setControladorVistas(ControladorEntreJuegoVista controladorVistas) {
		this.controladorVistas = controladorVistas;
	}

	// Operaciones de interfaz ControladorEntreJuegoVista

	public Partida iniciar(AbstractFactory factory) {
		generadorNivel.cambiarFabrica(factory);
		partidaActual = generadorNivel.generarNivel();

		registrarObservers();
		controladorVistas.mostrarPantallaPartida();

		partidaActual.setJuego(this);

		return partidaActual;
	}

	protected void registrarObservers() {
		registrarObserverJugador(partidaActual.getJugador());
		registrarObserversParaEntidades(partidaActual.getPowerUps());
		registrarObserversParaEntidades(partidaActual.getBloques());
		registrarObserversParaEntidades(partidaActual.getEnemigos());
	}

	protected void registrarObserverJugador(Jugador jugador) {
		Observer observerJugador = controladorVistas.registrarEntidad(jugador);
		jugador.registrarObserver(observerJugador);
	}

	protected void registrarObserversParaEntidades(List<? extends Entidad> entidades) {
		for (Entidad entidad : entidades) {
			Observer observer = controladorVistas.registrarEntidadLogica(entidad);
			entidad.registrarObserver(observer);
		}
	}

	// Generar niveles
	public void ganarNivel(Jugador jugador) {

		if (generadorNivel.getContador() == 1 || generadorNivel.getContador() == 2) {
			numeroNivelActual++;
			controladorVistas.mostrarPantallaEntreNivel();
			generadorNivel.generarRutaArchivo();
			generadorNivel.generarNivel();

		}

		if (generadorNivel.getContador() == 3) {
			controladorVistas.mostrarPantallaGanarJuego();
		}
	}

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Juego juego = new Juego();
					ControladorVistas controladorVistas = new ControladorVistas(juego);
					juego.setControladorVistas(controladorVistas);
					controladorVistas.mostrarPantallaInicial();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
}