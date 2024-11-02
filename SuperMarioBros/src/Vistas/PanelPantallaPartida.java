package Vistas;

import Comportamiento.Camara;
import Comportamiento.KeyInput;
import Entidades.EntidadesDinamicas.Jugador;
import Fabricas.MarioFactory;
import Fabricas.SpiderManFactory;
import Juego.EntidadJugador;
import Juego.EntidadLogica;
import Juego.Partida;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JViewport;

import org.w3c.dom.events.MouseEvent;
import Comportamiento.Temporizador;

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
	protected JLabel puntos = new JLabel();
	protected JLabel vidas = new JLabel();
	protected JLabel tiempo = new JLabel();

	private JPanel panelTransicion;
	private JButton nextLevel;

	public PanelPantallaPartida(ControladorDeVistas controladorVistas) {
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

		agregarPanelPartidaConFondoYScroll();

		temporizador = new Temporizador();

		start();
	}

	public void agregarPanelPartidaConFondoYScroll() {
		// Crear un JLabel para el fondo del panel
		imagenFondo = new JLabel();
		ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/ImagenesVentanas/CaminoMario.jpg"));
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

	public void etiquetaPuntos() {
		puntos.setText("puntos: " + jugador.getPuntos());
		puntos.setFont(new Font(Font.MONOSPACED, Font.BOLD, 24));
		puntos.setForeground(Color.WHITE);
		puntos.setVisible(true);
		puntos.setBounds(600, 10, 200, 50);
		add(puntos, 0);
		revalidate();
		repaint();
	}

	public void actualizarPuntos() {
		puntos.setText("score: " + jugador.getPuntos());
		revalidate();
		repaint();
	}

	public void actualizarVidas() {
		vidas.setText("vidas: " + jugador.getVidas());
		revalidate();
		repaint();
	}

	public void etiquetaVidas() {
		vidas.setText("vidas: " + jugador.getVidas());
		vidas.setFont(new Font(Font.MONOSPACED, Font.BOLD, 24));
		vidas.setForeground(Color.WHITE);
		vidas.setVisible(true);
		vidas.setBounds(450, 10, 200, 50);
		add(vidas, 0);
		revalidate();
		repaint();
	}

	public void etiquetaTiempo(){
		tiempo.setText("Tiempo: \n"+ temporizador.getTiempo());
		tiempo.setFont(new Font(Font.MONOSPACED, Font.BOLD, 24));
		tiempo.setForeground(Color.WHITE);
		tiempo.setVisible(true);
		tiempo.setBounds(150, 10, 200, 50);
		add(tiempo,0);
		temporizador.setActivo(true);
		revalidate();
		repaint();
	}

	public void actualizarTiempo(){
		tiempo.setText("Tiempo: \n"+ temporizador.getTiempo());
	}

	public Temporizador getTemporizador(){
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

	//test
	public Observer agregarEntidadesLogicasPanelPartida(EntidadLogica entidadLogica) {
		ObserverEntidades observerEntidad = new ObserverEntidades(entidadLogica);
		observerEntidad.setEnabled(true);
		
		observerEntidad.setAlignmentX(jugador.getPosX());
		observerEntidad.setLocation(jugador.getPosX(), (int)jugador.getPosY());

		panelPartida.add(observerEntidad, 0);
		panelPantallaPartida.add(observerEntidad, 0);
		add(observerEntidad, 0);
		this.add(observerEntidad,0);
		scrollPane.add(observerEntidad,0);
		add(observerEntidad,0);
		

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

	public void cargarNivel(Partida partida) {
		partidaActual = partida;
		jugador = partidaActual.getJugador();
		panelPartida = new JPanel();
		panelPartida.setBounds(0, 0, 800, 600);
		panelPartida.setVisible(true);
		if (partidaActual != null) {
			this.addKeyListener(new KeyInput(partidaActual));
		}
		this.requestFocus();
		etiquetaPuntos();
		etiquetaVidas();
		etiquetaTiempo();
	}

	private synchronized void start() {
		thread = new Thread(this);
		thread.start();

		running = true;
	}

	private synchronized void stop() {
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
			partidaActual.tick(this);
			actualizarCamara();
			temporizador.tick();
			actualizarTiempo();
		}
	}

	public Partida getPartidaActual() {
		return partidaActual;
	}

	public void mostrarImagenEntreNivel() {
		// Si el panel de transición ya existe, simplemente muéstralo
		if (panelTransicion != null) {
			panelTransicion.setVisible(true);
			revalidate();
			repaint();
			return;
		}
		// Crear un JLabel para el fondo del panel
		JLabel fondoEntreNivel = new JLabel();
		ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/ImagenesVentanas/pantallaInicial.png"));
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

		// Agrega el panel de transición a `PanelPantallaPartida`
		add(panelTransicion, Integer.valueOf(1));
		revalidate();
		repaint();

		nextLevel = new JButton();
		nextLevel.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100, (ConstantesVistas.PANEL_ALTO / 2) - 150, 165, 68);
		nextLevel.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonStart.png")));
		transparentarBoton(nextLevel);
		registrarOyenteBotonNextLevel();
		panelTransicion.add(botonNextLevel(), 0);
	}

	protected JButton botonNextLevel() {
		nextLevel = new JButton();
		nextLevel.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100, (ConstantesVistas.PANEL_ALTO / 2) - 150, 165, 68);
		nextLevel.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonStart.png")));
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
				controladorVistas.getJuego().getGeneradorNivel().generarNivel();
				controladorVistas.accionarInicioJuego(new MarioFactory());
			}
		});
	}

	public void refrescar() {
		this.removeAll();
	}

	public JPanel getPanelPartida(){
		return panelPartida;
	}

}