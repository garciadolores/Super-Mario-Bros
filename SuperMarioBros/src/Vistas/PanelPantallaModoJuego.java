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
import javax.swing.JPanel;

import Fabricas.MarioFactory;
import Fabricas.SpiderManFactory;

public class PanelPantallaModoJuego extends JPanel{
	private ControladorDeVistas controladorVistas;
	private JLabel imagenFondo;
	private JButton botonJuegoMario;
	private JButton botonJuegoSpiderMan;
	private static final long serialVersionUID = 1L;
	
	public PanelPantallaModoJuego(ControladorDeVistas controladorVistas) {
		this.controladorVistas = controladorVistas;
		setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		setLayout(null);
		agregarImagenFondo();
		agregarBotonIniciarJuegoMario();
		agregarBotonIniciarJuegoSpiderMan();
	}
	
	protected void agregarImagenFondo() {
		imagenFondo = new JLabel();
		ImageIcon iconoImagen = new ImageIcon(this.getClass().getResource("/ImagenesVentanas/pantallaInicial.png"));	
		Image imagenEscalada = iconoImagen.getImage().getScaledInstance(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO, Image.SCALE_SMOOTH);
		Icon iconoImagenEscalado = new ImageIcon(imagenEscalada);
		imagenFondo.setIcon(iconoImagenEscalado);
		imagenFondo.setBounds(0,0, ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
		add(imagenFondo);
	}
	
	protected void agregarBotonIniciarJuegoMario() {
        botonJuegoMario = new JButton();
        botonJuegoMario.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 85 ,(ConstantesVistas.PANEL_ALTO / 2) - 50 , 68 , 68);
        botonJuegoMario.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonJuegoMario.png")));
        transparentarBoton(botonJuegoMario);
        registrarOyenteBotonJuegoMario();
        add(botonJuegoMario, 0);
    }

    protected void agregarBotonIniciarJuegoSpiderMan() {
        botonJuegoSpiderMan = new JButton();
        botonJuegoSpiderMan.setBounds((ConstantesVistas.PANEL_ANCHO / 2) - 17 ,(ConstantesVistas.PANEL_ALTO / 2) - 50 , 68 , 68);
        botonJuegoSpiderMan.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonJuegoSpiderMan.png")));
        transparentarBoton(botonJuegoSpiderMan);
        registrarOyenteBotonJuegoSpiderMan();
        add(botonJuegoSpiderMan, 0);
    }
    
	protected void registrarOyenteBotonJuegoMario() {
		botonJuegoMario.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVistas.getPanelPantallaPartida().cambiarFabrica(new MarioFactory());
				controladorVistas.getPanelPantallaPartida().agregarPanelPartidaConFondoYScroll();
				controladorVistas.accionarInicioJuego(new MarioFactory());
			}
		});
		botonJuegoMario.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				botonJuegoMario.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonJuegoMarioMarcado.png")));
			}
			public void mouseExited(MouseEvent e) {
				botonJuegoMario.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonJuegoMario.png")));
			}
		});
	}
	
	protected void registrarOyenteBotonJuegoSpiderMan() {
		botonJuegoSpiderMan.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				controladorVistas.getPanelPantallaPartida().cambiarFabrica(new SpiderManFactory());
				controladorVistas.getPanelPantallaPartida().agregarPanelPartidaConFondoYScroll();
				controladorVistas.accionarInicioJuego(new SpiderManFactory());
			}
		});
		botonJuegoSpiderMan.addMouseListener(new MouseAdapter() {
			public void mouseEntered(MouseEvent e) {
				botonJuegoSpiderMan.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonJuegoSpiderManMarcado.png")));
			}
			public void mouseExited(MouseEvent e) {
				botonJuegoSpiderMan.setIcon(new ImageIcon(this.getClass().getResource("/ImagenesVentanas/botonJuegoSpiderMan.png")));
			}
		});
	}
	
	protected void transparentarBoton(JButton boton) {
		boton.setOpaque(false);
		boton.setBorderPainted(false);
		boton.setContentAreaFilled(false);
	}
}