package Vistas;

import Comportamiento.Camara;
import Comportamiento.KeyInput;
import Juego.EntidadJugador;
import Juego.EntidadLogica;
import Juego.Partida;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.image.BufferStrategy;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JViewport;

import java.awt.Graphics;
import java.awt.Graphics2D;

public class PanelPantallaPartida extends JLayeredPane implements Runnable {
	private static final long serialVersionUID = 1L;
	private ControladorDeVistas controladorVistas;
	private JLabel imagenFondo;
	private JLabel jugador;
	private JPanel panelPartida;
	private JScrollPane panelPantallaPartida;
	protected ObserverJugador observer;
	protected Camara camara;
	private JScrollPane scrollPane;
	protected int limiteDerecho = 800;

	private Thread thread;
	private boolean running;
	private Partida partidaActual;

	public PanelPantallaPartida(ControladorDeVistas controladorVistas) {
		this.controladorVistas = controladorVistas;
		setFocusable(true);
		requestFocusInWindow();
		setLayout(null);
		JLayeredPane layeredPane = new JLayeredPane();
		layeredPane.setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO));
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		// setupKeyBindings();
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

		start();
	}

	public void agregarPanelPartidaConFondoYScroll() {
		// Crear un JLabel para el fondo del panel
		imagenFondo = new JLabel();
		ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/ImagenesVentanas/CaminoMario.jpg"));
		imagenFondo.setIcon(iconoImagen);
		imagenFondo.setLayout(null);
		imagenFondo.setBounds(0, 0, 8192, 625); // Asegúrate de que el tamaño coincide con la imagen

		// Crear el panel de partida que contendrá el fondo y otras entidades
		panelPartida = new JPanel(null);
		panelPartida.setPreferredSize(new Dimension(8161, 600)); // Mantén el ancho grande
		panelPartida.setLayout(null); // Asegúrate de que el layout sea null para poder usar setBounds
		panelPartida.add(imagenFondo); // Primero agregar el fondo

		// Crear el JScrollPane y establecer políticas de barras de desplazamiento
		panelPantallaPartida = new JScrollPane(panelPartida);
		panelPantallaPartida.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER); // Barra horizontal
																									// siempre visible
		panelPantallaPartida.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER); // Oculta la barra
																								// vertical
		panelPantallaPartida.setBounds(0, 0, 800, 600); // Asegúrate de que este tamaño se ajuste a lo que deseas

		// Establece el tamaño preferido del JScrollPane para que muestre correctamente
		// el contenido
		panelPantallaPartida.setPreferredSize(new Dimension(800, 600)); // Establece el tamaño preferido

		// Agregar el JScrollPane al panel
		add(panelPantallaPartida, 0); // Agregar al fondo
		revalidate(); // Asegúrate de que el layout se actualice
		repaint(); // Vuelve a dibujar la interfaz
	}

	private void actualizarCamara() {

		int jugadorX = partidaActual.getJugador().getPosicionX();

		// Mover el viewport para seguir al jugador
		JViewport viewport = scrollPane.getViewport();

		// Calcular la nueva posición del viewport
		int nuevaVistaX = Math.max(0, jugadorX - viewport.getWidth() / 2);

		// Cambiar la posición del viewport
		viewport.setViewPosition(new Point(nuevaVistaX, viewport.getViewPosition().y));

		// System.out.println(panelPantallaPartida.getHorizontalScrollBar().getValue());
		panelPantallaPartida.getHorizontalScrollBar().setValue(nuevaVistaX);
	}

	// Modifica el método agregarJugador y agregarEntidadesLogicas
	public Observer agregarJugador(EntidadJugador entidadJugador) {
		ObserverJugador observerJugador = new ObserverJugador(this, entidadJugador);
		observer = observerJugador;
		add(observerJugador, 0);
		panelPartida.add(observerJugador, 0); // Agrega al panel de partida, no a this
		revalidate();
		repaint();
		return observerJugador;
	}

	public Observer agregarEntidadesLogicas(EntidadLogica entidadLogica) {
		ObserverEntidades observerEntidad = new ObserverEntidades(entidadLogica);
		panelPartida.add(observerEntidad, 0); // Agrega al panel de partida, no a this
		revalidate();
		repaint();
		return observerEntidad;
	}

	public void cargarNivel(Partida partida) {
		System.out.println("Cargando Nivel 1");
		partidaActual = partida;
		panelPartida = new JPanel();
		panelPartida.setBounds(0, 0, 800, 600);
		panelPartida.setVisible(true);
		if (partidaActual != null) {
			this.addKeyListener(new KeyInput(partidaActual));
		}
		this.requestFocus();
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
			// TODO Auto-generated catch block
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
			partidaActual.tick(this); // Asegúrate de que esta línea se está ejecutando correctamente
			actualizarCamara(); // Mueve la cámara después de actualizar el estado del jugador y enemigos
		}
	}

	public Partida getPartidaActual() {
		return partidaActual;
	}

	public int getLimiteDerecho() {
		// El límite derecho es el ancho total del panelPartida
		return panelPartida.getWidth();
	}

	public int getLimiteIzquierdo() {
		// El límite izquierdo es 0 (el inicio del nivel)
		return 0;
	}

}