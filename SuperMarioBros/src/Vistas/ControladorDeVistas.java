package Vistas;

import Fabricas.AbstractFactory;

public interface ControladorDeVistas {
	public void accionarInicioJuego(AbstractFactory factory);
	public void accionarPantallaPuntajes();
	public void accionarPantallaModoJuego();
	public void cambiarModoJuego(int modo);
}
