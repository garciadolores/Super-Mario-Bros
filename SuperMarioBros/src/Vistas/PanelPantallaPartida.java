package Vistas;

import Comportamiento.Camara;
import Juego.EntidadJugador;
import Juego.EntidadLogica;
import java.awt.Dimension;
import java.awt.Image;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.InputMap;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import Entidades.EntidadesDinamicas.EntidadDinamica;
import Juego.EntidadJugador;
import Juego.EntidadLogica;

public class PanelPantallaPartida extends JLayeredPane{
	private static final long serialVersionUID = 1L;
	@SuppressWarnings("unused")
	private ControladorDeVistas controladorVistas;
	private JLabel imagenFondo;
	@SuppressWarnings("unused")
	private JLabel jugador;
	private JPanel panelPartida;
	private JScrollPane panelPantallaPartida;
	protected ObserverJugador observer;
	protected Camara camara;
	private JScrollPane scrollPane;
	
	public PanelPantallaPartida(ControladorDeVistas controladorVistas) {
		this.controladorVistas = controladorVistas;
		setFocusable(true);
		requestFocusInWindow();
		setLayout(null);
		JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO));
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setupKeyBindings();
		// Crear el panel que contiene el juego (el área de juego)
        panelPartida = new JPanel();
        panelPartida.setLayout(null);
        panelPartida.setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO));

        // Crear la cámara (JScrollPane)
        scrollPane = new JScrollPane(panelPartida);
        scrollPane.setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO));
        scrollPane.setBounds(0, 0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);

        add(scrollPane); // Añadir la cámara al panel
		agregarPanelPartidaConFondoYScroll();
	}

	private void setupKeyBindings() {
        InputMap inputMap = getInputMap(WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getActionMap();

        // Asignar la acción a la tecla "D"
        inputMap.put(KeyStroke.getKeyStroke("D"), "moverDerecha");
        actionMap.put("moverDerecha", new MoverDerechaAction());

		//Asignar la accion a la tecla "A"
		inputMap.put(KeyStroke.getKeyStroke("A"), "moverIzquierda");
		actionMap.put("moverIzquierda", new MoverIzquierdaAction());

		// Asignar la acción a la tecla "W" (saltar)
		inputMap.put(KeyStroke.getKeyStroke("W"), "saltar");
		actionMap.put("saltar", new SaltarAction());
    }

    private class MoverDerechaAction extends AbstractAction {
        @Override
        public void actionPerformed(ActionEvent e) {
            System.out.println("Tecla D presionada");
			int actualX = observer.getX();
            int actualY = observer.getY();
            int nuevoX = actualX + 5; // Incrementar la posición X del jugador
            observer.setBounds(nuevoX, actualY, observer.getWidth(), observer.getHeight());

            // Mover la cámara para seguir al jugador
            actualizarCamara(nuevoX, actualY);
			revalidate();
			repaint();
        }
    }

	private class MoverIzquierdaAction extends AbstractAction {
		@Override
		public void actionPerformed(ActionEvent e){
			System.out.println("Tecla A presionada");
			// Mover el jugador a la izquierda
            int actualX = observer.getX();
            int actualY = observer.getY();
            int nuevoX = actualX - 5; // Decrementar la posición X del jugador
            observer.setBounds(nuevoX, actualY, observer.getWidth(), observer.getHeight());

            // Mover la cámara para seguir al jugador
            actualizarCamara(nuevoX, actualY);
			revalidate();
			repaint();
		}
	}

	private class SaltarAction extends AbstractAction {
		private final int ALTURA_SALTO = 50; // Altura máxima del salto
		private final int VELOCIDAD_SALTO = 5; // Cuánto sube por cada tick
		private final int VELOCIDAD_CAIDA = 5; // Cuánto baja por cada tick (gravedad)
		private boolean enElAire = false; // Para controlar si ya está en el aire
	
		@Override
		public void actionPerformed(ActionEvent e) {
			if (!enElAire) {
				enElAire = true; // El jugador está saltando
	
				// Correr el salto en un nuevo hilo para no bloquear la interfaz
				new Thread(() -> {
					int alturaInicial = observer.getY();
					int alturaActual = alturaInicial;
	
					// Subir el jugador hasta la altura máxima del salto
					while (alturaActual > alturaInicial - ALTURA_SALTO) {
						alturaActual -= VELOCIDAD_SALTO;
						observer.setBounds(observer.getX(), alturaActual, observer.getWidth(), observer.getHeight());
						actualizarCamara(observer.getX(), alturaActual); // Actualizar la cámara
						revalidate();
						repaint();
						
						try {
							Thread.sleep(20); // Pequeña pausa para simular el movimiento
						} catch (InterruptedException ex) {
							ex.printStackTrace();
						}
					}
	
					// Simular la caída (gravedad)
					while (alturaActual < alturaInicial) {
						alturaActual += VELOCIDAD_CAIDA;
						observer.setBounds(observer.getX(), alturaActual, observer.getWidth(), observer.getHeight());
						actualizarCamara(observer.getX(), alturaActual); // Actualizar la cámara
						revalidate();
						repaint();
	
						try {
							Thread.sleep(20); // Pequeña pausa para simular el movimiento
						} catch (InterruptedException ex) {
							ex.printStackTrace();
						}
					}
					// Una vez que el jugador cae al suelo, termina el salto
					enElAire = false;
				}).start();
				/*
				new Thread(() -> {
					while (true) {
						if (enElAire) { // Si el jugador está en el aire
							if (isKeyPressed("A")) { // Comprueba si la tecla A está siendo presionada
								moverIzquierdaEnAire(); // Función para mover a la izquierda
							} else if (isKeyPressed("D")) { // Comprueba si la tecla D está siendo presionada
								moverDerechaEnAire(); // Función para mover a la derecha
							}
						}
						try {
							Thread.sleep(20); // Pausa pequeña
						} catch (InterruptedException ex) {
							ex.printStackTrace();
						}
					}
				}).start();*/
			}
		}
	}

	private void actualizarCamara(int jugadorX, int jugadorY) {
        System.out.println("Actualizando cámara..."); // Línea de debug
    // Obtener el tamaño del viewport
    JViewport viewport = scrollPane.getViewport();

    // Centrar el viewport en la posición del jugador
    int viewportWidth = viewport.getWidth();
    int viewportHeight = viewport.getHeight();

    // Calcular nueva posición para el viewport
    int nuevaVistaX = Math.max(0, jugadorX - viewportWidth / 2);
    int nuevaVistaY = Math.max(0, jugadorY - viewportHeight / 2);

    // Asegurarse de no desplazar el viewport fuera de los límites
    Point posicionVista = new Point(nuevaVistaX, nuevaVistaY);
    viewport.setViewPosition(posicionVista);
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
	    panelPantallaPartida.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS); // Barra horizontal siempre visible
	    panelPantallaPartida.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER); // Oculta la barra vertical
	    panelPantallaPartida.setBounds(0, 0, 800, 600); // Asegúrate de que este tamaño se ajuste a lo que deseas

	    // Establece el tamaño preferido del JScrollPane para que muestre correctamente el contenido
	    panelPantallaPartida.setPreferredSize(new Dimension(800, 600)); // Establece el tamaño preferido

	    // Agregar el JScrollPane al panel
	    add(panelPantallaPartida, 0); // Agregar al fondo
	    revalidate(); // Asegúrate de que el layout se actualice
	    repaint();    // Vuelve a dibujar la interfaz
	}

	// Modifica el método agregarJugador y agregarEntidadesLogicas
	public Observer agregarJugador(EntidadJugador entidadJugador) {
	    ObserverJugador observerJugador = new ObserverJugador(this, entidadJugador);
	    observer = observerJugador;
		add(observerJugador,0);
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

}