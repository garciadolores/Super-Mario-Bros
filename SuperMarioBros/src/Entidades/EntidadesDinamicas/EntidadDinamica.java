package Entidades.EntidadesDinamicas;

import Fabricas.Sprite;
import Juego.Entidad;

public abstract class EntidadDinamica extends Entidad {

	protected int posicionX;
	protected int posicionY;
	
	protected EntidadDinamica(Sprite sprite, int x, int y) {
		super(sprite, x, y);
	}

	public int getPosX() {
		return posicionX;
	}

	public int getPosY() {
		return posicionY;
	}
}
