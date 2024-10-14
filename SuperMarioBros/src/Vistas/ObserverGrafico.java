package Vistas;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

import Juego.EntidadJugador;
import Juego.EntidadLogica;

// Abstraccion de los dos tipos de observadores disponibles (grafico y jugador)
// Encapsula todo el comportamiento en comun.

public abstract class ObserverGrafico extends JLabel implements Observer{
	
	private static final long serialVersionUID = 1L;
	private EntidadLogica entidad_observada;
	
	protected ObserverGrafico(EntidadLogica entidad_observada) {
		super();
		this.entidad_observada = entidad_observada;
	}
	
	protected ObserverGrafico(EntidadJugador jugadorObservado) {
		super();
		this.entidad_observada = jugadorObservado;
	}
	
	public void actualizar() {
		actualizar_imagen();
		actualizar_posicion_tamano();
	}
	
	protected void actualizar_imagen() {
		String ruta_imagen = entidad_observada.getSprite().getRutaImagen();
		ImageIcon icono = new ImageIcon(getClass().getResource(ruta_imagen));
		setIcon(icono);
	}
	
	protected void actualizar_posicion_tamano() {
		int x = AdaptadorPosicionPixel.transformarX(entidad_observada.getPosX());
		int y = AdaptadorPosicionPixel.transformarY(entidad_observada.getPosY());
		int ancho = this.getIcon().getIconWidth();
		int alto = this.getIcon().getIconHeight();
		setBounds(x, y, ancho, alto);
	}
}
