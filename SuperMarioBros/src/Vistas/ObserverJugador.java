package Vistas;

import Fabricas.Sprite;
import Juego.EntidadJugador;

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

	public EntidadJugador getJugador(){
		return jugadorObservado;
	}
	
	public void actualizar() {
		super.actualizar();
		//panelPantallaCarreras.actualizar_scroll_hacia_jugador(jugadorObservado);
	}
}
