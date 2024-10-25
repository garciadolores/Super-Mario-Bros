package Juego;

import Fabricas.Sprite;
import Vistas.Observer;

public interface EntidadLogica {
	public Sprite getSprite();

	public int getPosX();

	public float getPosY();

	public void setObserver(Observer observerEntidad);
}
