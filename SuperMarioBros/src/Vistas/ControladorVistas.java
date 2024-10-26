package Vistas;

import java.awt.Container;
import java.util.List;

import javax.swing.JFrame;

import Comportamiento.GeneradorNivel;
import Comportamiento.KeyInput;
import Entidades.EntidadesDinamicas.EntidadDinamica;
//import Entidades.EntidadesDinamicas.EntidadDinamica;
import Entidades.EntidadesDinamicas.Jugador;
import Fabricas.AbstractFactory;
//import Juego.Entidad;
import Juego.EntidadJugador;
import Juego.EntidadLogica;
import Juego.Juego;
import Juego.Partida;

public class ControladorVistas implements ControladorDeVistas, ControladorEntreJuegoVista {
	protected JFrame ventana;
	protected PanelPantallaPrincipal panelPantallaPrincipal;
	protected PanelPantallaPartida panelPantallaPartida;
	protected PanelPantallaModoJuego panelPantallaModoJuego;
	//añado el panel de puntaje
	protected PanelPantallaPuntaje panelPantallaPuntaje;
	protected Juego juego;

	public ControladorVistas(Juego juego) {
		this.juego = juego;
		panelPantallaPrincipal = new PanelPantallaPrincipal(this);
		panelPantallaPartida = new PanelPantallaPartida(this);
		panelPantallaModoJuego = new PanelPantallaModoJuego(this);
		//aca inicializo el panel puntaje 
		panelPantallaPuntaje = new PanelPantallaPuntaje(this);
		configurarVentana();
		registrarOyenteVentana();
	}

	public void registrarOyenteVentana() {

	}

	public void configurarVentana() {
		ventana = new JFrame("Super Mario Bros");
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		ventana.setResizable(false);
		ventana.setSize(ConstantesVistas.VENTANA_ANCHO, ConstantesVistas.VENTANA_ALTO);
		ventana.setLocationRelativeTo(null);
		ventana.setVisible(true);
	}

	@Override
	public void mostrarPantallaFinJuego() {
		// TODO Auto-generated method stub

	}

	@Override
	public void mostrarPantallaPartida() {
		// TODO Auto-generated method stub

	}

	@Override
	public void accionarInicioJuego(AbstractFactory factory) {

		// GeneradorNivel nuevoGen = new GeneradorNivel(factory);
		// Partida partidaActual = nuevoGen.generarNivel();

		ventana.setContentPane(panelPantallaPartida);
		Partida partidaActual = juego.iniciar(factory);

		panelPantallaPartida.cargarNivel(partidaActual);
		panelPantallaPartida.requestFocus();
		refrescar();
	}

	@Override
	public void accionarPantallaPuntajes() {
		ventana.setContentPane(panelPantallaPuntaje);
        List<String> puntajes = juego.obtenerTop5Jugadores();
		VentanaRanking ventanaModal = new VentanaRanking(ventana, puntajes); 
        ventanaModal.setVisible(true);
        //panelPantallaPuntaje.mostrarPuntajes(puntajes);
		ventana.requestFocus();
        panelPantallaPrincipal.setVisible(true);
		ventana.setContentPane(panelPantallaPrincipal);
		ventana.revalidate();
		ventana.repaint();
        refrescar();
		/*ventana.setContentPane(panelPantallaPuntaje);
        List<String> puntajes = juego.obtenerTop5Jugadores();
        panelPantallaPuntaje.mostrarPuntajes(puntajes);
        refrescar();*/ 		
	}

	@Override
	public void accionarPantallaModoJuego() {
		ventana.setContentPane(panelPantallaModoJuego);
		refrescar();
	}

	@Override
	public void cambiarModoJuego(int modo) {
		// TODO Auto-generated method stub

	}

	public void mostrarPantallaInicial() {
		ventana.setContentPane(panelPantallaPrincipal);
		refrescar();
	}

	public void refrescar() {
		ventana.revalidate();
		ventana.repaint();
	}

	@Override
	public Observer registrarEntidad(EntidadJugador entidadJugador) {
		Observer observerJugador = panelPantallaPartida.agregarJugador(entidadJugador);
		refrescar();
		return observerJugador;
	}

	@Override
	public Observer registrarEntidad(Jugador jugador) {
		Observer observerJugador = panelPantallaPartida.agregarJugador(jugador);
		refrescar();
		return observerJugador;
	}

	@Override
	public Observer registrarEntidadLogica(EntidadLogica entidadLogica) {
		Observer observerEntidad = panelPantallaPartida.agregarEntidadesLogicas(entidadLogica);
		entidadLogica.setObserver(observerEntidad);
		refrescar();
		return observerEntidad;
	}

}