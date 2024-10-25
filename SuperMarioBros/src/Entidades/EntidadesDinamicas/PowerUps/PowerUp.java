package Entidades.EntidadesDinamicas.PowerUps;

import Comportamiento.Visitor;
import Entidades.EntidadesDinamicas.EntidadDinamica;
import Entidades.EntidadesDinamicas.Jugador;
import Fabricas.Sprite;
import Vistas.Observer;

public abstract class PowerUp extends EntidadDinamica {

	protected PowerUp(Sprite sprite, int x, int y) {
		super(sprite, x, y);
	}

	public abstract void visitar(Jugador jugador);

	
	public abstract Observer getObserver();
}