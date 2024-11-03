package Juego;

import java.awt.EventQueue;
import java.util.List;
import Comportamiento.GeneradorNivel;
import Comportamiento.Musica;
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
	// protected int numeroNivelActual = 1;

	public Juego() {
		fabrica = new MarioFactory();
		generadorNivel = new GeneradorNivel(fabrica, "/Juego/nivelMario-1.txt");
	}

	public GeneradorNivel getGeneradorNivel() {
		return generadorNivel;
	}

	// Operaciones para launcher

	public void setControladorVistas(ControladorEntreJuegoVista controladorVistas) {
		this.controladorVistas = controladorVistas;
	}

	// Operaciones de interfaz ControladorEntreJuegoVista

	public Partida iniciar(AbstractFactory factory, Musica musica) {
		generadorNivel.cambiarFabrica(factory);
		partidaActual = generadorNivel.generarNivel();
		partidaActual.setFabrica(factory);
		partidaActual.setMusica(musica);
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

		// si esta en el nivel 1
		if (generadorNivel.getRutaArchivo().equals("/Juego/nivelMario-1.txt")) {
			controladorVistas.mostrarPantallaEntreNivel();
			generadorNivel.setRutaArchivo("/Juego/nivelMario-2.txt");
			registrarObservers();

		} else if (generadorNivel.getRutaArchivo().equals("/Juego/nivelMario-2.txt")) {
			controladorVistas.mostrarPantallaEntreNivel();
			generadorNivel.setRutaArchivo("/Juego/nivelMario-3.txt");
			registrarObservers();

		} else if (generadorNivel.getRutaArchivo().equals("/Juego/nivelMario-3.txt")) {
			controladorVistas.mostrarPantallaEntreNivel();

		}
		controladorVistas.accionarInicioJuego(fabrica);
	}

	// // Generar niveles
	// public void ganarNivel(Jugador jugador) {
	// if (generadorNivel.getRutaArchivo().equals("/Juego/nivelMario-1.txt")) {
	// controladorVistas.mostrarPantallaEntreNivel();
	// generadorNivel.setRutaArchivo("/Juego/nivelMario-2.txt");
	// } else if (generadorNivel.getRutaArchivo().equals("/Juego/nivelMario-2.txt"))
	// {
	// controladorVistas.mostrarPantallaEntreNivel();
	// generadorNivel.setRutaArchivo("/Juego/nivelMario-3.txt");
	// } else if (generadorNivel.getRutaArchivo().equals("/Juego/nivelMario-3.txt"))
	// {
	// controladorVistas.mostrarPantallaGanarJuego();
	// return; // Detenemos la secuencia de niveles al finalizar el juego
	// }

	// // Volver a cargar el nivel después de la pantalla de transición
	// controladorVistas.accionarInicioJuego(fabrica);
	// }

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