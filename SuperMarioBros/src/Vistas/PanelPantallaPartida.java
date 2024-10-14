package Vistas;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Image;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;

import Entidades.EntidadesDinamicas.EntidadDinamica;
import Juego.EntidadJugador;

public class PanelPantallaPartida extends JPanel{
	private static final long serialVersionUID = 1L;
	private ControladorDeVistas controladorVistas;
	private JLabel imagenFondo;
	private JLabel jugador;
	private JPanel panelPartida;
	
	public PanelPantallaPartida(ControladorDeVistas controladorVistas) {
		this.controladorVistas = controladorVistas;
		setLayout(null);
		JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO));
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		agregarImagenFondo();
		//agregarEntidadesDinamicas();
	}


	public void agregarImagenFondo() {
		imagenFondo = new JLabel();
		ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/Imagenes/fondoPantallaPartida.png"));	
		Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO, Image.SCALE_SMOOTH);
		Icon iconoImagenEscalado = new ImageIcon(imagenEscalada);
		imagenFondo.setIcon(iconoImagenEscalado);
		imagenFondo.setBounds(0,0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		add(imagenFondo);
	}

	public Observer agregarJugador(EntidadJugador entidadJugador) {
		ObserverJugador observerJugador = new ObserverJugador(this, entidadJugador);
		add(observerJugador,0);
		revalidate();
		repaint();
		return observerJugador;
	}

	public Observer agregarEntidadesDinamicas(EntidadDinamica entidadDinamica) {
		ObserverEntidades observerEntidad = new ObserverEntidades(entidadDinamica);
		imagenFondo.add(observerEntidad);	
		return observerEntidad;
	}
}
