package Entidades.EntidadesEstaticas;

import Fabricas.Sprite;
import Juego.Entidad;

public abstract class EntidadEstatica extends Entidad{

	protected int posicionX;
	protected int posicionY;
	
	protected EntidadEstatica(Sprite sprite, int x, int y) {
		super(sprite, x, y);
	}

	public int getPosX() {
		return posicionX;
	}

	public int getPosY() {
		return posicionY;
	}
}
