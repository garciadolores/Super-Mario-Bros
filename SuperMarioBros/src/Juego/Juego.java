package Juego;

import java.awt.EventQueue;
import java.util.List;
import javax.swing.JFrame;
import Comportamiento.GeneradorNivel;
import Entidades.EntidadesDinamicas.Jugador;
import Fabricas.AbstractFactory;
import Fabricas.MarioFactory;
//import Fabricas.SpiderManFactory;
//*import Comportamiento.GeneradorNivel;
import Vistas.ControladorEntreJuegoVista;
import Vistas.ControladorVistas;
import java.util.ArrayList;
import Vistas.Observer;
import Vistas.ObserverJugador;

public class Juego {
	
	protected ControladorEntreJuegoVista controladorVistas;
	protected GeneradorNivel generadorNivel;
	protected MarioFactory fabrica;
	protected Partida partidaActual;
	protected ObserverJugador observerJ;
	
	public Juego() {
		fabrica = new MarioFactory();
		generadorNivel = new GeneradorNivel(fabrica);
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
		for(Entidad entidad : entidades) {
			Observer observer = controladorVistas.registrarEntidadLogica(entidad);
			entidad.registrarObserver(observer);
		}
	}

	
	public static void main(String [] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Juego juego = new Juego();
					ControladorVistas controladorVistas = new ControladorVistas(juego);
					juego.setControladorVistas(controladorVistas);
					//juego.iniciar();
					controladorVistas.mostrarPantallaInicial();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public List<String> obtenerTop5Jugadores() {
	    List<String> lista = new ArrayList<>();
	    //agregar puntajes despues de hacer que mario obtenga puntos matando los enemigos.
	    //ejemplo
	    lista.add("top 1 : 5000 puntos");
		return lista;	
    }
}