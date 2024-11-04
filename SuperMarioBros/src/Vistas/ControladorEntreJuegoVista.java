package Vistas;

import Entidades.EntidadesDinamicas.EntidadDinamica;
import Entidades.EntidadesDinamicas.Jugador;
import Fabricas.AbstractFactory;
import Juego.Entidad;
import Juego.EntidadJugador;
import Juego.EntidadLogica;

public interface ControladorEntreJuegoVista {
	public Observer registrarEntidad(Jugador jugador);

	public Observer registrarEntidad(EntidadJugador entidadJugador);

	public Observer registrarEntidadLogica(EntidadLogica entidadLogica);

	public void mostrarPantallaFinJuego();

	public void mostrarPantallaPartida();

	public void mostrarPantallaGanarJuego();

	public void mostrarPantallaEntreNivel();

	public void accionarInicioJuego(AbstractFactory factory);

	public PanelPantallaPartida getPanel();

	public void reiniciarJuego();
}
