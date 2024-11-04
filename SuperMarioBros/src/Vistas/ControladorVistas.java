package Vistas;

import java.awt.Dialog;
import java.awt.Dimension;

import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import Comportamiento.GeneradorNivel;
import Comportamiento.KeyInput;
import Comportamiento.Musica;
import Entidades.EntidadesDinamicas.EntidadDinamica;
//import Entidades.EntidadesDinamicas.EntidadDinamica;
import Entidades.EntidadesDinamicas.Jugador;
import Entidades.EntidadesDinamicas.PowerUps.PowerUp;
import Fabricas.AbstractFactory;
//import Juego.Entidad;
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
import java.util.List;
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
	
    protected PanelPantallaNombre panelPantallaNombre;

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
        
		//lo del nombre
		panelPantallaNombre = new PanelPantallaNombre(this);

		musica = new Musica();
		configurarVentana();
		registrarOyenteVentana();

		// Ranking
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

		// guardado de top jugadores ranking
		ventana.addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent e) {
				// codigoTemporal para mostrar ranking,hasta tener implementado
				// el final de partida
				// a falta de final de partida,se guarda cuando se cierra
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
	public void mostrarPantallaPartida() {
		// TODO Auto-generated method stub

	}

	@Override
	public void mostrarPantallaGanarJuego() {
		// Crear un JLabel para el fondo del panel
		JLabel fondoGanarPartida = new JLabel();
		ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/ImagenesVentanas/pantallaInicial.png"));
		fondoGanarPartida.setIcon(iconoImagen);
		fondoGanarPartida.setLayout(null);
		fondoGanarPartida.setBounds(0, 0, 8192, 625);

		// Podria generar un boton que diga exit juego, y otro que diga volver al menu
		// principal

	}

	@Override
	public void mostrarPantallaEntreNivel() {
		panelPantallaPartida.refrescar();
		panelPantallaPartida.mostrarImagenEntreNivel();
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
		// 1. Crear el PanelPantallaPuntaje
		PanelPantallaPuntaje panelPuntajes = new PanelPantallaPuntaje(this); // Asumiendo que PanelPantallaPuntaje
																				// necesita el ControladorDeVistas

		panelPuntajes.mostrarRanking(topJugadores);

		// 2. Crear el JDialog
		JDialog dialog = new JDialog(ventana, "Top 5 jugadores", Dialog.ModalityType.APPLICATION_MODAL); // Usando 'ventana'
																									// como padre

		// 3. Agregar el panel al diálogo
		dialog.getContentPane().add(panelPuntajes);

		// 4. Configurar y mostrar el diálogo
		dialog.pack();
		dialog.setLocationRelativeTo(null); // Centrar en la pantalla
		// dialog.setVisible(true);
	}
    
	//lo del nombre
	public void accionarPantallaNombre() {
		panelPantallaNombre.PedirElNombre(); // Muestra el JDialog para el nombre
	
		// Al cerrar el JDialog, cambiamos a la pantalla de selección de modos de juego
		//accionarPantallaModoJuego();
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

	private void cierreDeJuego() {
		try {
			if (topJugadores != null) {
				int puntos = panelPantallaPartida.getPartidaActual().getJugador().getPuntos();
				String NomJugador = panelPantallaNombre.getNombreJugador();
				topJugadores.agregarJugadorRanking(new PuntosJugador(" Nombre: " + NomJugador, puntos));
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