package Vistas;

import Juego.EntidadJugador;
import javax.swing.ImageIcon;

public class ObserverJugador extends ObserverGrafico{

	private static final long serialVersionUID = 7017967195998406908L;
	@SuppressWarnings("unused")
	private PanelPantallaPartida panelPantallaCarreras;
	@SuppressWarnings("unused")
	private EntidadJugador jugadorObservado;
	
	public ObserverJugador(PanelPantallaPartida panelPantallaCarreras, EntidadJugador jugadorObservado) {
		super(jugadorObservado);
		this.panelPantallaCarreras = panelPantallaCarreras;
		this.jugadorObservado = jugadorObservado;
		actualizar();
	}

	public void actualizarImagen() {
		String ruta_imagen = jugadorObservado.getSprite().getRutaImagen();
		ImageIcon icono = new ImageIcon(getClass().getResource(ruta_imagen));
		setIcon(icono);
	}

	public EntidadJugador getJugador(){
		return jugadorObservado;
	}
	
	public void actualizar() {
		super.actualizar();
		//panelPantallaCarreras.actualizar_scroll_hacia_jugador(jugadorObservado);
	}
}
