package Vistas;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
//import Juego.Juego;

public class PanelPantallaPrincipal extends JLayeredPane {

	private static final long serialVersionUID = -3884090044789061650L;
	private ControladorDeVistas controladorVistas;
	private JLabel imagenFondo;
	private JButton botonIniciar;
	private JButton botonPuntajes;

	public PanelPantallaPrincipal(ControladorDeVistas controladorVistas) {
		this.controladorVistas = controladorVistas;
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);
		agregarImagenFondo();
		agregarBotonIniciar();
		agregarBotonPuntaje();
	}

	protected void agregarImagenFondo() {
		imagenFondo = new JLabel();
		ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/ImagenesVentanas/pantallaInicial.png"));
		Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVistas.PANEL_ANCHO,
				ConstantesVistas.PANEL_ALTO, Image.SCALE_SMOOTH);
		Icon iconoImagenEscalado = new ImageIcon(imagenEscalada);
		imagenFondo.setIcon(iconoImagenEscalado);
		imagenFondo.setBounds(0, 0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		add(imagenFondo);
	}

	protected void agregarBotonIniciar() {
		botonIniciar = new JButton();
		botonIniciar.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100, (ConstantesVistas.PANEL_ALTO / 2) - 150, 165,
				68);
		botonIniciar.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonStart.png")));
		transparentarBoton(botonIniciar);
		registrarOyenteBotonIniciar();
		add(botonIniciar, 0);
	}

	protected void agregarBotonPuntaje() {
		botonPuntajes = new JButton();
		botonPuntajes.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 100, ConstantesVistas.PANEL_ALTO - 370, 165, 68);
		botonPuntajes.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonRanking.png")));
		transparentarBoton(botonPuntajes);
		registrarOyenteBotonPuntajes();
		add(botonPuntajes, 0);
	}

	protected void registrarOyenteBotonIniciar() {
		botonIniciar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//aca va el accionar del panel nombre
				controladorVistas.accionarPantallaNombre();
				//--------------------------------------
				controladorVistas.accionarPantallaModoJuego();
			}
		});

		botonIniciar.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				botonIniciar
						.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonStartMarcado.png")));
			}

			public void mouseExited(MouseEvent e) {
				botonIniciar.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonStart.png")));
			}
		});
	}

	protected void registrarOyenteBotonPuntajes() {
		botonPuntajes.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVistas.accionarPantallaPuntajes();
			}
		});

		botonPuntajes.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				botonPuntajes.setIcon(
						new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonRankingMarcado.png")));
			}

			public void mouseExited(MouseEvent e) {
				botonPuntajes.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonRanking.png")));
			}
		});
	}

	protected void transparentarBoton(JButton boton) {
		boton.setOpaque(false);
		boton.setBorderPainted(false);
		boton.setContentAreaFilled(false);
	}
}
