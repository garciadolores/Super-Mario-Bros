package Vistas;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.InputMap;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

import Fabricas.MarioFactory;

public class PanelPantallaDerrota extends JPanel {
	
	private static final long serialVersionUID = 1L;
	private ControladorDeVistas controladorVistas;
    private JLabel imagenFondo;
    private JButton botonRetry;
    private JButton botonRanking;

    public PanelPantallaDerrota(ControladorDeVistas controladorVistas) {
        this.controladorVistas = controladorVistas;
        setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
        setLayout(null);
        agregarImagenFondo();
    }

    protected void agregarImagenFondo() {
    	imagenFondo = new JLabel();
        ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/ImagenesVentanas/gameOver.png"));
        Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO, Image.SCALE_SMOOTH);
        Icon icono_imagen_escalado = new ImageIcon(imagenEscalada);
        imagenFondo.setIcon(icono_imagen_escalado);
        setPreferredSize(new Dimension(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO));
        imagenFondo.setBounds(0, 0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
        agregarBotonRetry();
        agregarBotonRanking();
        add(imagenFondo);
		revalidate();
		repaint();
    }
    
	protected void agregarBotonRetry() {
		botonRetry = new JButton();
		botonRetry.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 150  ,(ConstantesVistas.PANEL_ALTO / 2) , 274 , 58);
		botonRetry.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/retryDesmarcado.png")));
		transparentarBoton(botonRetry);
		registrarOyenteBotonRetry(); 
		add(botonRetry);
		revalidate();
		repaint();
	}
	
	protected void agregarBotonRanking() {
		botonRanking = new JButton();
		botonRanking.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 150  ,(ConstantesVistas.PANEL_ALTO / 2) + 57 , 270 , 57);
		botonRanking.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/rankingDesmarcado.png")));
		transparentarBoton(botonRanking);
		registrarOyenteBotonRanking(); 
		add(botonRanking);
		revalidate();
		repaint();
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
    
	protected void transparentarBoton(JButton boton) {
		boton.setOpaque(false);
		boton.setBorderPainted(false);
		boton.setContentAreaFilled(false);
	}
	
	protected void registrarOyenteBotonRetry() {
		botonRetry.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVistas.getJuego().reiniciarJuego();
			}
		});
		
		botonRetry.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				botonRetry.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/retryMarcado.png")));
				botonRetry.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 170  ,(ConstantesVistas.PANEL_ALTO / 2), 274, 58);
			}
			public void mouseExited(MouseEvent e) {
				botonRetry.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/retryDesmarcado.png")));
				botonRetry.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 150  ,(ConstantesVistas.PANEL_ALTO / 2) , 274 , 58);
			}
		});
	}
}