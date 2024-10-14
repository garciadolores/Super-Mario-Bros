package Vistas;

//import java.awt.BorderLayout;
import java.awt.Dimension;
//import java.awt.Image;
//import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

//import Entidades.EntidadesDinamicas.EntidadDinamica;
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
	
	public PanelPantallaPartida(ControladorDeVistas controladorVistas) {
		this.controladorVistas = controladorVistas;
		//setLayout(null);
		JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO));
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		//agregarImagenFondo();
		//agregarEntidadesLogicas();
		agregarPanelParreraConFondoYScroll();
	}


	/*public void agregarImagenFondo() {
		imagenFondo = new JLabel();
		ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/ImagenesVentanas/fondoPantallaPartida.png"));	
		Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO, Image.SCALE_SMOOTH);
		Icon iconoImagenEscalado = new ImageIcon(imagenEscalada);
		imagenFondo.setIcon(iconoImagenEscalado);
		imagenFondo.setBounds(0,0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		add(imagenFondo);
		revalidate();
		repaint();
	}*/

	public void agregarPanelParreraConFondoYScroll() {
	    // Crear un JLabel para el fondo del panel
	    imagenFondo = new JLabel();
	    ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/ImagenesVentanas/ruta-1.png"));
	    imagenFondo.setIcon(iconoImagen);
	    imagenFondo.setLayout(null);
	    imagenFondo.setBounds(0, 0, 8192, 625); // Asegúrate de que el tamaño coincide con la imagen

	    // Crear el panel de partida que contendrá el fondo y otras entidades
	    panelPartida = new JPanel(null);
	    panelPartida.setPreferredSize(new Dimension(8192, 625)); // Mantén el ancho grande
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
