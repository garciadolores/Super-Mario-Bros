package Vistas;

import java.awt.Dialog;
import javax.swing.JDialog;
import javax.swing.JFrame;
import Comportamiento.Musica;
import Entidades.EntidadesDinamicas.Jugador;
import Entidades.EntidadesDinamicas.PowerUps.PowerUp;
import Fabricas.AbstractFactory;
import Juego.EntidadJugador;
import Juego.EntidadLogica;
import Juego.Juego;
import Juego.Partida;
import Juego.TopJugadores;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ControladorVistas implements ControladorDeVistas, ControladorEntreJuegoVista {
	protected JFrame ventana;
	protected PanelPantallaPrincipal panelPantallaPrincipal;
	protected PanelPantallaPartida panelPantallaPartida;
	protected PanelPantallaModoJuego panelPantallaModoJuego;
	protected PanelPantallaPuntaje panelPantallaPuntaje;
	protected PanelPantallaDerrota panelPantallaDerrota;
	protected PanelPantallaGanar panelPantallaGanar;
	protected Juego juego;
	protected TopJugadores topJugadores;
	protected Musica musica;
	protected Partida partidaActual;

	public ControladorVistas(Juego juego) {
		this.juego = juego;
		panelPantallaPrincipal = new PanelPantallaPrincipal(this);
		panelPantallaPartida = new PanelPantallaPartida(this, juego.getFactory());
		panelPantallaModoJuego = new PanelPantallaModoJuego(this);
		panelPantallaPuntaje = new PanelPantallaPuntaje(this);
		panelPantallaDerrota = new PanelPantallaDerrota(this);
		panelPantallaGanar = new PanelPantallaGanar(this);
		musica = new Musica();
		configurarVentana();
		registrarOyenteVentana();

		topJugadores = new TopJugadores();
		inicioTopJugadores();
	}

	public Juego getJuego() {
		return juego;
	}

	public PanelPantallaPartida getPanelPantallaPartida() {
		return panelPantallaPartida;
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
		ventana.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				if (panelPantallaPartida.getPartidaActual() != null) {
					cierreDeJuego();
				}
			}
		});
	}

	public PanelPantallaPartida getPanel() {
		return panelPantallaPartida;
	}

	@Override
	public void mostrarPantallaFinJuego() {
		ventana.setContentPane(panelPantallaDerrota);
		panelPantallaDerrota.requestFocus();
		refrescar();
	}

	@Override
	public void mostrarPantallaGanarJuego() {
		ventana.setContentPane(panelPantallaGanar);
		panelPantallaGanar.requestFocus();
		refrescar();
	}

	@Override
	public void mostrarPantallaEntreNivel() {
		panelPantallaPartida.refrescar();
		panelPantallaPartida.mostrarImagenEntreNivel();
	}

	public void reiniciarJuego() {
		this.mostrarPantallaInicial();
	}

	@Override
	public void accionarInicioJuego(AbstractFactory factory) {
		ventana.setContentPane(panelPantallaPartida);
		partidaActual = juego.iniciar(factory, musica);
		musica.reproducirMusicaDeFondo();
		panelPantallaPartida.cargarNivel(partidaActual, musica);
		partidaActual.setMover(true);
		panelPantallaPartida.requestFocus();
		refrescar();
	}

	@Override
	public void accionarPantallaPuntajes() {
		PanelPantallaPuntaje panelPuntajes = new PanelPantallaPuntaje(this);
		panelPuntajes.mostrarRanking(topJugadores);
		JDialog dialog = new JDialog(ventana, "Ranking", Dialog.ModalityType.APPLICATION_MODAL);
		dialog.getContentPane().add(panelPuntajes);
		dialog.pack();
		dialog.setLocationRelativeTo(null);
	}

	@Override
	public void accionarPantallaModoJuego() {
		ventana.setContentPane(panelPantallaModoJuego);
		refrescar();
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

	private void cierreDeJuego() {
		try {
			if (topJugadores != null) {
				int puntos = panelPantallaPartida.getPartidaActual().getJugador().getPuntos();
				topJugadores.agregarJugadorRanking(new PuntosJugador(" Jugador", puntos));
			}
			FileOutputStream fileOutputStream = new FileOutputStream("./score.tdp");
			ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
			objectOutputStream.writeObject(this.topJugadores);
			objectOutputStream.flush();
			objectOutputStream.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void inicioTopJugadores() {
		try {
			FileInputStream fileInputStream = new FileInputStream("./score.tdp");
			ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
			topJugadores = (TopJugadores) objectInputStream.readObject();
			objectInputStream.close();
		} catch (FileNotFoundException e) {
		} catch (IOException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public void mostrarPowerUp(PowerUp powerUp) {
		Observer observer = panelPantallaPartida.agregarEntidadesLogicas(powerUp);
		powerUp.setObserver(observer);
	}
}