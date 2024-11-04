package Vistas;

import Fabricas.AbstractFactory;
import Juego.Juego;

public interface ControladorDeVistas {
	public void accionarInicioJuego(AbstractFactory factory);

	public void accionarPantallaPuntajes();

	public void accionarPantallaModoJuego();

	public Juego getJuego();

	public PanelPantallaPartida getPanelPantallaPartida();
}