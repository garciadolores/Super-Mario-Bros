package Entidades.EntidadesDinamicas.PowerUps;

import Entidades.EntidadesDinamicas.EntidadDinamica;
import Entidades.EntidadesDinamicas.Jugador;
import Fabricas.Sprite;
import Vistas.Observer;

public abstract class PowerUp extends EntidadDinamica /* implements Runnable */ {
	protected int velocidadX;
	protected float velocidadY;
	protected boolean sube;
	protected int posFinal, posInicial;

	protected PowerUp(Sprite sprite, int x, int y) {
		super(sprite, x, y);
		posFinal = y - 32;
		posInicial = y;
		sube = false;
	}

	public abstract void visitar(Jugador jugador);

	public abstract Observer getObserver();

	public abstract void tick();

	public void setSube(boolean sube) {
		if (y != posFinal) {
			this.sube = sube;
		}
	}
}
