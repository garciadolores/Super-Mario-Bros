package Vistas;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelPantallaGanar extends JPanel {

	private static final long serialVersionUID = 1L;
	private ControladorDeVistas controladorVistas;
	private JLabel imagenFondo;
	private JButton botonInicio;
	private JButton botonRanking;

	public PanelPantallaGanar(ControladorDeVistas controladorVistas) {
		this.controladorVistas = controladorVistas;
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);
		agregarImagenFondo();

	}

	protected void agregarImagenFondo() {
		imagenFondo = new JLabel();
		ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/ImagenesVentanas/imagenGanarPartida.png"));
		Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVistas.PANEL_ANCHO,ConstantesVistas.PANEL_ALTO, Image.SCALE_SMOOTH);
		Icon icono_imagen_escalado = new ImageIcon(imagenEscalada);
		imagenFondo.setIcon(icono_imagen_escalado);
		setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO));
		imagenFondo.setBounds(0, 0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		botonInicio();
        botonRanking();
		add(imagenFondo);
		revalidate();
		repaint();
	}

	protected void botonInicio() {
		botonInicio = new JButton();
		botonInicio.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 180, (ConstantesVistas.PANEL_ALTO / 2), 310, 60);
		botonInicio.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonVolverAInicio.png")));
		transparentarBoton(botonInicio);
		registrarOyenteBotonInicio();
		add(botonInicio);
		revalidate();
		repaint();
	}

	protected void botonRanking() {
		botonRanking = new JButton();
		botonRanking.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 150  ,(ConstantesVistas.PANEL_ALTO / 2) + 57 , 270 , 57);
		botonRanking.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/rankingDesmarcado.png")));
		transparentarBoton(botonRanking);
		registrarOyenteBotonRanking(); 
		add(botonRanking);
		revalidate();
		repaint();
	}

	protected void transparentarBoton(JButton boton) {
		boton.setOpaque(false);
		boton.setBorderPainted(false);
		boton.setContentAreaFilled(false);
	}

	protected void registrarOyenteBotonInicio() {
		botonInicio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVistas.getJuego().reiniciarJuego();
			}
		});

		botonInicio.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				botonInicio.setIcon(
						new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonVolverAInicioMarcado.png")));
				botonInicio.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 180, (ConstantesVistas.PANEL_ALTO / 2), 310,
						60);
			}

			public void mouseExited(MouseEvent e) {
				botonInicio.setIcon(
						new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonVolverAInicio.png")));
				botonInicio.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 180, (ConstantesVistas.PANEL_ALTO / 2), 310,
						60);
			}
		});
	}

	protected void registrarOyenteBotonRanking() {
		botonRanking.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
                controladorVistas.accionarPantallaPuntajes();
                //controladorVistas.getPanelPantallaPuntaje().setDireccion(850,767);
				controladorVistas.getJuego().reiniciarJuego();
			}
		});
		
		botonRanking.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				botonRanking.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/rankingMarcado.png")));
				botonRanking.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 170  ,(ConstantesVistas.PANEL_ALTO / 2) + 57, 293, 57);
			}
			public void mouseExited(MouseEvent e) {
				botonRanking.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/rankingDesmarcado.png")));
				botonRanking.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 150  ,(ConstantesVistas.PANEL_ALTO / 2) + 57, 270 , 57);
			}
		});
	}
}