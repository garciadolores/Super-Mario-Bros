package Vistas;

import Comportamiento.Camara;
import Comportamiento.KeyInput;
import Comportamiento.Musica;
import Entidades.EntidadesDinamicas.Jugador;
import Fabricas.AbstractFactory;
import Fabricas.MarioFactory;
import Fabricas.SpiderManFactory;
import Fabricas.Sprite;
import Juego.EntidadJugador;
import Juego.EntidadLogica;
import Juego.Partida;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JViewport;

import java.awt.event.MouseEvent;
import Comportamiento.Temporizador;
import java.awt.event.MouseAdapter;

public class PanelPantallaPartida extends JLayeredPane implements Runnable {
	private static final long serialVersionUID = 1L;
	private ControladorDeVistas controladorVistas;
	private JLabel imagenFondo;
	private JPanel panelPartida;
	private Jugador jugador;
	private JScrollPane panelPantallaPartida;
	protected ObserverJugador observer;
	protected Camara camara;
	private JScrollPane scrollPane;
	protected int limiteDerecho = 800;
	protected Temporizador temporizador;

	private Thread thread;
	private boolean running;
	private Partida partidaActual;
	private AbstractFactory fabrica;
	protected JLabel puntos = new JLabel();
	protected JLabel vidas = new JLabel();
	protected JLabel monedas = new JLabel();
	protected JLabel tiempo = new JLabel();
	private boolean musicaAcelerada = false;
	private boolean perdio = false;
	private JPanel panelTransicion;
	private JButton nextLevel;
	protected PanelPantallaPartida panel = this;
	protected Timer reiniciarNivel;

	public PanelPantallaPartida(ControladorDeVistas controladorVistas, AbstractFactory factory) {
		this.controladorVistas = controladorVistas;
		setFocusable(true);
		requestFocusInWindow();
		setLayout(null);
		JLayeredPane layeredPane = new JLayeredPane();
		layeredPane.setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO));
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		// Crear el panel que contiene el juego
		panelPartida = new JPanel();
		panelPartida.setLayout(null);
		panelPartida.setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO));

		// Crear la camara
		scrollPane = new JScrollPane(panelPartida);
		scrollPane.setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO));
		scrollPane.setBounds(0, 0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
		add(scrollPane);

		temporizador = new Temporizador();

		start();
	}

	public void cargarNivel(Partida partida, Musica musica) {
		partidaActual = partida;
		fabrica = partida.getFabrica();
		jugador = partidaActual.getJugador();
		panelPartida = new JPanel();
		panelPartida.setBounds(0, 0, 800, 600);
		panelPartida.setVisible(true);
		if (partidaActual != null) {
			this.addKeyListener(new KeyInput(partidaActual, musica));
		}
		this.requestFocus();
		etiquetaPuntos();
		etiquetaVidas();
		etiquetaJugador();
		etiquetaNivel();
		etiquetaMonedas();
		etiquetaTiempo();
	}

	public void cambiarFabrica(AbstractFactory factory) {
		fabrica = factory;
	}

	public void agregarPanelPartidaConFondoYScroll() {
		// Crear un JLabel para el fondo del panel
		imagenFondo = new JLabel();
		ImageIcon iconoImagen = new ImageIcon(
				this.getClass().getResource("/ImagenesVentanas/Camino-" + fabrica.toString() + ".jpg"));
		imagenFondo.setIcon(iconoImagen);
		imagenFondo.setLayout(null);
		imagenFondo.setBounds(0, 0, 8192, 625);

		// Crear el panel de partida que contendrá el fondo y otras entidades
		panelPartida = new JPanel(null);
		panelPartida.setPreferredSize(new Dimension(8161, 600));
		panelPartida.setLayout(null);
		panelPartida.add(imagenFondo);
		panelPantallaPartida = new JScrollPane(panelPartida);
		panelPantallaPartida.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		panelPantallaPartida.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
		panelPantallaPartida.setBounds(0, 0, 800, 600);
		panelPantallaPartida.setPreferredSize(new Dimension(800, 600));
		add(panelPantallaPartida, 0);
		revalidate();
		repaint();
	}

	private void actualizarCamara() {

		// Mover el viewport para seguir al jugador

		int jugadorX = partidaActual.getJugador().getPosX();

		JViewport viewport = scrollPane.getViewport();
		int nuevaVistaX = Math.max(0, jugadorX - viewport.getWidth() / 2);
		viewport.setViewPosition(new Point(nuevaVistaX, viewport.getViewPosition().y));
		panelPantallaPartida.getHorizontalScrollBar().setValue(nuevaVistaX);
	}

	// test
	public JScrollPane getScrollPane() {
		return scrollPane;
	}

	public void etiquetaJugador() {
		try {
			InputStream is = getClass().getResourceAsStream("/Comportamiento/fuente.ttf");
			JLabel etiquetaJugador = new JLabel();
			etiquetaJugador.setText(fabrica.toString());
			Font pixelFont = Font.createFont(Font.TRUETYPE_FONT, is).deriveFont(14f);
			etiquetaJugador.setFont(pixelFont);
			etiquetaJugador.setForeground(Color.WHITE);
			etiquetaJugador.setVisible(true);
			etiquetaJugador.setBounds(10, 0, 200, 50);
			add(etiquetaJugador, 0);
			revalidate();
			repaint();
		} catch (FontFormatException | IOException e) {
			e.printStackTrace();
		}
	}

	public void etiquetaPuntos() {
		try {
			InputStream is = getClass().getResourceAsStream("/Comportamiento/fuente.ttf");
			puntos.setText("score:" + jugador.getPuntos());
			Font pixelFont = Font.createFont(Font.TRUETYPE_FONT, is).deriveFont(14f);
			puntos.setFont(pixelFont);
			puntos.setForeground(Color.WHITE);
			puntos.setVisible(true);
			puntos.setBounds(10, 20, 200, 50);
			add(puntos, 0);
			revalidate();
			repaint();
		} catch (FontFormatException | IOException e) {
			e.printStackTrace();
		}
	}

	public void actualizarPuntos() {
		puntos.setText("score:" + jugador.getPuntos());
		revalidate();
		repaint();
	}

	public void actualizarVidas() {
		vidas.setText("vidas:" + jugador.getVidas());
		revalidate();
		repaint();
	}

	public void actualizarMonedas() {
		monedas.setText("x:" + jugador.getMonedas());
		revalidate();
		repaint();
	}

	public void etiquetaVidas() {
		try {
			InputStream is = getClass().getResourceAsStream("/Comportamiento/fuente.ttf");
			vidas.setText("vidas:" + jugador.getVidas());
			Font pixelFont = Font.createFont(Font.TRUETYPE_FONT, is).deriveFont(14f);
			vidas.setFont(pixelFont);
			vidas.setForeground(Color.WHITE);
			vidas.setVisible(true);
			vidas.setBounds(170, 20, 200, 50);
			add(vidas, 0);
			revalidate();
			repaint();
		} catch (FontFormatException | IOException e) {
			e.printStackTrace();
		}
	}

	public void etiquetaMonedas() {
		try {
			InputStream is = getClass().getResourceAsStream("/Comportamiento/fuente.ttf");
			monedas.setText("x" + jugador.getMonedas());
			Font pixelFont = Font.createFont(Font.TRUETYPE_FONT, is).deriveFont(14f);
			monedas.setFont(pixelFont);
			monedas.setForeground(Color.WHITE);
			monedas.setVisible(true);
			monedas.setBounds(470, 20, 200, 50);
			add(monedas, 0);
			JLabel iconoMoneda = new JLabel();
			ImageIcon iconoImagen = new ImageIcon(
					this.getClass().getResource("/ImagenesEntidades/" + fabrica.toString() + "/PowerUps/Moneda.png"));
			iconoMoneda.setIcon(iconoImagen);
			iconoMoneda.setBounds(430, 25, 30, 30);
			add(iconoMoneda, 0);
			revalidate();
			repaint();
		} catch (FontFormatException | IOException e) {
			e.printStackTrace();
		}
	}

	public void etiquetaNivel() {
		try {
			InputStream is = getClass().getResourceAsStream("/Comportamiento/fuente.ttf");
			JLabel etiquetaNivel = new JLabel();
			etiquetaNivel.setText("nivel " + controladorVistas.getJuego().getNumeroNivel());
			Font pixelFont = Font.createFont(Font.TRUETYPE_FONT, is).deriveFont(14f);
			etiquetaNivel.setFont(pixelFont);
			etiquetaNivel.setForeground(Color.WHITE);
			etiquetaNivel.setVisible(true);
			etiquetaNivel.setBounds(300, 20, 200, 50);
			add(etiquetaNivel, 0);
			revalidate();
			repaint();
		} catch (FontFormatException | IOException e) {
			e.printStackTrace();
		}
	}

	public void etiquetaTiempo() {
		try {
			InputStream is = getClass().getResourceAsStream("/Comportamiento/fuente.ttf");
			Font pixelFont = Font.createFont(Font.TRUETYPE_FONT, is).deriveFont(14f);
			tiempo.setText("Tiempo: \n" + temporizador.getTiempo());
			tiempo.setFont(pixelFont);
			tiempo.setForeground(Color.WHITE);
			tiempo.setVisible(true);
			tiempo.setBounds(600, 20, 200, 50);
			add(tiempo, 0);
			temporizador.setActivo(true);
			revalidate();
			repaint();
		} catch (FontFormatException | IOException e) {
			e.printStackTrace();
		}
	}

	public void actualizarTiempo() {
		if (temporizador.getActivo()) {
			tiempo.setText("Tiempo: \n" + temporizador.getTiempo());
		}
	}

	public Temporizador getTemporizador() {
		return temporizador;
	}

	public Observer agregarJugador(EntidadJugador entidadJugador) {
		ObserverJugador observerJugador = new ObserverJugador(this, entidadJugador);
		observer = observerJugador;
		add(observerJugador, 0);
		panelPartida.add(observerJugador, 0);
		revalidate();
		repaint();
		return observerJugador;
	}

	public Observer agregarEntidadesLogicas(EntidadLogica entidadLogica) {
		ObserverEntidades observerEntidad = new ObserverEntidades(entidadLogica);
		panelPartida.add(observerEntidad, 0);
		revalidate();
		repaint();
		return observerEntidad;
	}

	public Observer agregarEntidadesLogicasPanelPartida(EntidadLogica entidadLogica) {
		ObserverEntidades observerEntidad = new ObserverEntidades(entidadLogica);
		observerEntidad.setEnabled(true);

		revalidate();
		repaint();
		return observerEntidad;
	}

	public void eliminarObserver(ObserverEntidades observer) {
		observer.setVisible(false);
		this.remove(observer);
		this.revalidate();
		this.repaint();
	}

	public synchronized void start() {
		thread = new Thread(this);
		thread.start();

		running = true;
	}

	public synchronized void stop() {
		try {
			thread.join();
			running = false;
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void run() {
		long lastTime = System.nanoTime();
		double amountOfTicks = 60.0;
		double ns = 1000000000 / amountOfTicks;
		double delta = 0;
		long timer = System.currentTimeMillis();
		int frames = 0;
		int updates = 0;

		while (running) {
			long ahora = System.nanoTime();
			delta += (ahora - lastTime) / ns;
			lastTime = ahora;

			while (delta >= 1) {
				tick();
				updates++;
				delta--;
			}

			if (running) {
				repaint();
				frames++;
			}
		}
		stop();
	}

	public void tick() {
		if (partidaActual != null) {
			partidaActual.setTemporizador(temporizador);
			partidaActual.tick(this);
			actualizarCamara();
			temporizador.tick();
			actualizarTiempo();
		    if (temporizador.getTiempo() == 100 && !musicaAcelerada) {
		        partidaActual.getMusica().reproducirSonido("quedaPocoTiempo");
		        musicaAcelerada = true;
		    }
		    
		    if (temporizador.getTiempo() == 0 && !perdio) {
		    	partidaActual.getJugador().restarVidas();
		    	partidaActual.getJugador().morir();
		    	temporizador.setActivo(false);
		    	reiniciarNivel = new Timer();
		    	reiniciarNivel.schedule(new TimerTask() {
				       @Override
				       public void run() {
				    	   if (partidaActual.getJugador().getVidas() != 0)
				    		   partidaActual.getJuego().reiniciarNivel();
				    	   else if (partidaActual.getJugador().getVidas() == 0) {
				    		   partidaActual.getJuego().perderJuego();
				    	   }
				       }}, 3000);
		    	perdio = true;
		    }
		}
		
	}

	public Partida getPartidaActual() {
		return partidaActual;
	}

	public void mostrarImagenEntreNivel() {
		JLabel fondoEntreNivel = new JLabel();
		ImageIcon iconoImagen = new ImageIcon(
				this.getClass().getResource("/ImagenesVentanas/imagenEntreNiveles.jpg"));
		fondoEntreNivel.setIcon(iconoImagen);
		fondoEntreNivel.setLayout(null);
		fondoEntreNivel.setBounds(0, 0, 8192, 625);
		fondoEntreNivel.setVisible(true);
		// Crear el panel de transición que contendrá el fondo
		panelTransicion = new JPanel(null);
		panelTransicion.setPreferredSize(new Dimension(800, 600));
		panelTransicion.setLayout(null);
		panelTransicion.add(fondoEntreNivel);
		panelTransicion.setBounds(0, 0, 800, 600); // Cubre toda el área
		panelTransicion.setOpaque(false); // Deja que el fondo sea visible si es necesario

		// Agrega el panel de transición a PanelPantallaPartida
		add(panelTransicion, Integer.valueOf(1));
		revalidate();
		repaint();

		panelTransicion.add(botonNextLevel(), 0);
	}

	public void detener_hilos() {
		// esta_ejecutando = false;

		if (thread != null) {
			try {
				thread.join(1000); // Timeout de 1 segundo
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
	}

	protected JButton botonNextLevel() {
		nextLevel = new JButton();
		nextLevel.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 300, (ConstantesVistas.PANEL_ALTO / 2) - 60, 600,
				100);
		nextLevel.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonNextLevel.png")));
		transparentarBoton(nextLevel);
		registrarOyenteBotonNextLevel();

		return nextLevel;
	}

	protected void transparentarBoton(JButton boton) {
		boton.setOpaque(false);
		boton.setBorderPainted(false);
		boton.setContentAreaFilled(false);
	}

	protected void registrarOyenteBotonNextLevel() {
		nextLevel.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				refrescar();
				agregarPanelPartidaConFondoYScroll();
				controladorVistas.accionarInicioJuego(fabrica);
				revalidate();
				repaint();
			}
		});

		nextLevel.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				nextLevel.setIcon(
						new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonNextLevelMarcado.png")));
				nextLevel.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 300, (ConstantesVistas.PANEL_ALTO / 2) - 60,
						600,
						100);
			}

			public void mouseExited(MouseEvent e) {
				nextLevel.setIcon(
						new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonNextLevel.png")));
				nextLevel.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 300, (ConstantesVistas.PANEL_ALTO / 2) - 60,
						600,
						100);
			}
		});
	}

	public void reiniciarNivel() {
		refrescar();
		agregarPanelPartidaConFondoYScroll();
		controladorVistas.accionarInicioJuego(fabrica);
		revalidate();
		repaint();
	}

	public void refrescar() {
		this.removeAll();
	}

	public JPanel getPanelPartida() {
		return panelPartida;
	}

	public JScrollPane getPanelPantallaPartida() {
		return panelPantallaPartida;
	}
}