package Entidades.EntidadesDinamicas;

import Fabricas.Sprite;
import Juego.Entidad;

public abstract class EntidadDinamica extends Entidad {
	protected EntidadDinamica(Sprite sprite, int x, int y) {
		super(sprite, x, y);
	}

	public Sprite getSprite() {
		return sprite;
	}
	
	public int getX() {
		return x;
	}
	
	public float getY() {
		return y;
	}
	
	public void setX(int x) {
		this.x = x;
	}
	
	public void setY(float y) {
		this.y = y;
	}
}