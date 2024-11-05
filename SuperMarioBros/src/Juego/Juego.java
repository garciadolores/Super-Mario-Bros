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
import Vistas.ObserverEntidades;
import Vistas.ObserverJugador;

public class Juego {

	protected ControladorEntreJuegoVista controladorVistas;
	protected GeneradorNivel generadorNivel;
	protected AbstractFactory fabrica;
	protected Partida partidaActual;
	protected ObserverJugador observerJ;
	protected int numeroNivelActual = 1;

	public Juego() {
		fabrica = new MarioFactory();
		generadorNivel = new GeneradorNivel(fabrica, "/Juego/nivelMario-1.txt");
	}

	public AbstractFactory getFactory() {
		return fabrica;
	}

	public GeneradorNivel getGeneradorNivel() {
		return generadorNivel;
	}

	public void perderJuego() {
		partidaActual.getMusica().detenerMusicaDeQuedaPocoTiempo();
		partidaActual.limpiarEntidades();
		controladorVistas.getPanel().refrescar();
		controladorVistas.getPanel().revalidate();
		controladorVistas.getPanel().repaint();
		controladorVistas.mostrarPantallaFinJuego();
		generadorNivel.setRutaArchivo("/Juego/nivelMario-1.txt");
		
	}

	public void setControladorVistas(ControladorEntreJuegoVista controladorVistas) {
		this.controladorVistas = controladorVistas;
	}

	public Partida iniciar(AbstractFactory factory, Musica musica) {
		generadorNivel.cambiarFabrica(factory);
		partidaActual = generadorNivel.generarNivel();
		partidaActual.setFabrica(factory);
		partidaActual.setMusica(musica);
		registrarObservers();
		partidaActual.setJuego(this);
		return partidaActual;
	}

	public Partida getPartida() {
		return partidaActual;
	}

	public void registrarObservers() {
		registrarObserverJugador(partidaActual.getJugador());
		registrarObserversParaEntidades(partidaActual.getPowerUps());
		registrarObserversParaEntidades(partidaActual.getEnemigos());
		registrarObserversParaEntidades(partidaActual.getBloques());
	}

	public void eliminarObservers() {
		eliminarObserverEntidades(partidaActual.getPowerUps());
		eliminarObserverEntidades(partidaActual.getEnemigos());
		eliminarObserverEntidades(partidaActual.getBloques());
	}

	protected void eliminarObserverEntidades(List<? extends Entidad> entidades) {
		for (Entidad entidad : entidades) {
			controladorVistas.getPanel().eliminarObserver((ObserverEntidades) entidad.getObserver());
		}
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

	public int getNumeroNivel() {
		return numeroNivelActual;
	}

	public void reiniciarJuego() {
		generadorNivel.setRutaArchivo("/Juego/nivelMario-1.txt");
		controladorVistas.reiniciarJuego();
	}

	public void reiniciarNivel() {
		if (generadorNivel.getRutaArchivo().equals("/Juego/nivelMario-1.txt")) {
			numeroNivelActual = 1;
			partidaActual.getPanel().getTemporizador().reiniciarTemporizador();
			partidaActual.getMusica().detenerMusicaDeQuedaPocoTiempo();
			partidaActual.getPanel().reiniciarNivel();
		}

		if (generadorNivel.getRutaArchivo().equals("/Juego/nivelMario-2.txt")) {
			numeroNivelActual = 2;
			partidaActual.getPanel().getTemporizador().reiniciarTemporizador();
			partidaActual.getMusica().detenerMusicaDeQuedaPocoTiempo();
			partidaActual.getPanel().reiniciarNivel();
		}

		if (generadorNivel.getRutaArchivo().equals("/Juego/nivelMario-3.txt")) {
			numeroNivelActual = 3;
			partidaActual.getPanel().getTemporizador().reiniciarTemporizador();
			partidaActual.getMusica().detenerMusicaDeQuedaPocoTiempo();
			partidaActual.getPanel().reiniciarNivel();
		}
	}

	public void ganarNivel(Jugador jugador, Partida partida) {
		if (generadorNivel.getRutaArchivo().equals("/Juego/nivelMario-1.txt")) {
			numeroNivelActual = 2;
			controladorVistas.mostrarPantallaEntreNivel();
			partidaActual.getMusica().detenerMusicaDeFondo();
			partidaActual.getMusica().reproducirSonido("ganarNivel");
			partidaActual.setMover(false);
			partidaActual.limpiarEntidades();
			generadorNivel.setRutaArchivo("/Juego/nivelMario-2.txt");
			registrarObservers();
			partidaActual.getMusica().detenerMusicaDeQuedaPocoTiempo();
			
		} else if (generadorNivel.getRutaArchivo().equals("/Juego/nivelMario-2.txt")) {
			numeroNivelActual = 3;
			controladorVistas.mostrarPantallaEntreNivel();
			partidaActual.getMusica().detenerMusicaDeFondo();
			partidaActual.getMusica().reproducirSonido("ganarNivel");
			partidaActual.setMover(false);
			partidaActual.limpiarEntidades();
			generadorNivel.setRutaArchivo("/Juego/nivelMario-3.txt");
			registrarObservers();
			partidaActual.getMusica().detenerMusicaDeQuedaPocoTiempo();

		} else if (generadorNivel.getRutaArchivo().equals("/Juego/nivelMario-3.txt")) {
			partidaActual.limpiarEntidades();
			controladorVistas.mostrarPantallaGanarJuego();
			partidaActual.getMusica().detenerMusicaDeFondo();
			partidaActual.getMusica().reproducirSonido("ganarNivel");
			partidaActual.getMusica().detenerMusicaDeQuedaPocoTiempo();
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