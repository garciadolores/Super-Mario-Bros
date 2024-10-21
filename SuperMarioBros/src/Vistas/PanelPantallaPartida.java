package Vistas;

import Comportamiento.Camara;
import Comportamiento.KeyInput;
import Juego.EntidadJugador;
import Juego.EntidadLogica;
import Juego.Partida;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.ImageIcon;
import javax.swing.InputMap;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JViewport;
import javax.swing.KeyStroke;

public class PanelPantallaPartida extends JLayeredPane implements Runnable{
	private static final long serialVersionUID = 1L;
	private ControladorDeVistas controladorVistas;
	private JLabel imagenFondo;
	private JLabel jugador;
	private JPanel panelPartida;
	private JScrollPane panelPantallaPartida;
	protected ObserverJugador observer;
	protected Camara camara;
	private JScrollPane scrollPane;
	private static float marcaDerecha = 600;
	private static float marcaIzquierda = 600;
	private float vistaX;
	private float vistaY;
	
	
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
		//setupKeyBindings();
		// Crear el panel que contiene el juego 
        panelPartida = new JPanel();
        panelPartida.setLayout(null);
        panelPartida.setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO));

        // Crear la camara
        scrollPane = new JScrollPane(panelPartida);
        scrollPane.setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO));
        scrollPane.setBounds(0, 0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_NEVER);
        
        add(scrollPane); 
		agregarPanelPartidaConFondoYScroll();
        
        start();
	}

	/*
	private void setupKeyBindings() {

        InputMap inputMap = getInputMap(WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getActionMap();

        // Asignar la acción a la tecla "D"
        inputMap.put(KeyStroke.getKeyStroke("D"), "moverDerecha");
        actionMap.put("moverDerecha", new MoverDerechaAction());
        
        inputMap.put(KeyStroke.getKeyStroke("released D"), "moverDerechaSoltada");
        actionMap.put("moverDerechaSoltada", new MoverDerechaSoltadaAction());

		//Asignar la accion a la tecla "A"
		inputMap.put(KeyStroke.getKeyStroke("A"), "moverIzquierda");
		actionMap.put("moverIzquierda", new MoverIzquierdaAction());
		
	    inputMap.put(KeyStroke.getKeyStroke("released A"), "moverIzquierdaSoltada");
	    actionMap.put("moverIzquierdaSoltada", new MoverIzquierdaSoltadaAction());

		// Asignar la acción a la tecla "W" (saltar)
		inputMap.put(KeyStroke.getKeyStroke("W"), "saltar");
		actionMap.put("saltar", new SaltarAction());
    }
*/
  /* 
	private class MoverDerechaAction extends AbstractAction {
       
		private static final long serialVersionUID = 1L;

		@Override
        public void actionPerformed(ActionEvent e) {
            System.out.println("Tecla D presionada");
			int actualX = observer.getX();
            int actualY = observer.getY();
            int nuevoX = actualX + 5; // Incrementar la posicion X del jugador
            observer.setBounds(nuevoX, actualY, 32, 32);
            observer.getJugador().setSpriteDerecha();
            observer.actualizarImagen();
            // Mover la camara para seguir al jugador
            actualizarCamara(nuevoX, actualY);
			revalidate();
			repaint();
        }
    }
    
    private class MoverDerechaSoltadaAction extends AbstractAction {
       
		private static final long serialVersionUID = 1L;

		@Override
        public void actionPerformed(ActionEvent e) {
            observer.getJugador().setSpriteEstaticoDerecha();
            observer.actualizarImagen();
			revalidate();
			repaint();
        }
    }

	private class MoverIzquierdaAction extends AbstractAction {
		
		private static final long serialVersionUID = 1L;

		@Override
		public void actionPerformed(ActionEvent e){
			System.out.println("Tecla A presionada");
			// Mover el jugador a la izquierda
            int actualX = observer.getX();
            int actualY = observer.getY();
            int nuevoX = actualX - 5; // Decrementar la posicion X del jugador
            observer.setBounds(nuevoX, actualY, observer.getWidth(), observer.getHeight());
            observer.getJugador().setSpriteIzquierda();
            observer.actualizarImagen();
            // Mover la camara para seguir al jugador
            actualizarCamara(nuevoX, actualY);
			revalidate();
			repaint();
		}
	}
	
    private class MoverIzquierdaSoltadaAction extends AbstractAction {
       
		private static final long serialVersionUID = 1L;

		@Override
        public void actionPerformed(ActionEvent e) {
            observer.getJugador().setSpriteEstaticoIzquierda();
            observer.actualizarImagen();
			revalidate();
			repaint();
        }
    }

	private class SaltarAction extends AbstractAction {
		
		private static final long serialVersionUID = 1L;
		private final int ALTURA_SALTO = 50; // Altura maxima del salto
		private final int VELOCIDAD_SALTO = 5; // Cuanto sube por cada tick
		private final int VELOCIDAD_CAIDA = 5; // Cuanto baja por cada tick (gravedad)
		private boolean enElAire = false; // Para controlar si ya esta en el aire
	
		@Override
		public void actionPerformed(ActionEvent e) {
			if (!enElAire) {
				enElAire = true; // El jugador esta saltando
				observer.getJugador().setSpriteSaltando();
	            observer.actualizarImagen();
	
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
							Thread.sleep(20); 
						} catch (InterruptedException ex) {
							ex.printStackTrace();
						}
					}
	
					// Simular la caida (gravedad)
					while (alturaActual < alturaInicial) {
						alturaActual += VELOCIDAD_CAIDA;
						observer.setBounds(observer.getX(), alturaActual, observer.getWidth(), observer.getHeight());
						actualizarCamara(observer.getX(), alturaActual); 
						revalidate();
						repaint();
	
						try {
							Thread.sleep(20); 
						} catch (InterruptedException ex) {
							ex.printStackTrace();
						}
					}
					// Una vez que el jugador cae al suelo, termina el salto
					enElAire = false;
					observer.getJugador().setSpriteEstaticoDerecha();
		            observer.actualizarImagen();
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
				}).start();*//*
			}
		}
	}
*/
	/*public void scroll() {
		float limiteDerecho = vistaX + 800 - marcaDerecha;
		if () {
			
		}
	}*/
	
	private void actualizarCamara(int jugadorX, int jugadorY) {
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
	    revalidate();
	    repaint();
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
	
	public void cargarNivel(Partida partida) {
		System.out.println("Cargando Nivel 1");
		partidaActual = partida;
		panelPartida = new JPanel();
		panelPartida.setBounds(0, 0, 800, 600);
		panelPartida.setVisible(true);
		if(partidaActual != null) {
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
		
		while(running) {
			long ahora = System.nanoTime();
			delta += (ahora-lastTime)/ns;
			lastTime = ahora;
			
			while(delta >= 1) {
				tick();
				updates++;
				delta--;
			}
			
			if(running) {
				repaint();
				frames++;
				
			}
			
			//Muestra por consola
			if(System.currentTimeMillis() - timer > 1000) {
				timer += 1000;
				System.out.println("FPS: "+ frames + " TPS: "+ updates);
				updates = 0;
				frames = 0;
				if(partidaActual != null) {
					System.out.println("Posicion Jugador (x, y): ( " + partidaActual.getJugador().getPosX()+","+partidaActual.getJugador().getPosY()+" )");
					System.out.println("Vistas/panelPantallaPArtida--");
				}
			}
		}
		stop();
	}
	
	private void tick() {
		if(partidaActual != null) {
			partidaActual.tick();
		}
	}
	
	public Partida getPartidaActual() {
		return partidaActual;
	}

}