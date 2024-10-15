package Entidades.EntidadesEstaticas;

import Fabricas.Sprite;

public class Vacio extends EntidadEstatica{

	public Vacio(Sprite sprite, int x, int y) {
		super(sprite, x, y);
	}

	@Override
	public Sprite getSprite() {
		return null;
	}

	@Override
	public int getPosX() {
		return 0;
	}

	@Override
	public int getPosY() {
		return 0;
	}

}
