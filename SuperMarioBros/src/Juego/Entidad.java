package Juego;

import Fabricas.Sprite;
import Vistas.Observer;
import java.awt.Graphics;

public abstract class Entidad implements EntidadLogica {
	
	protected Sprite sprite;
	protected int x;
	protected float y;
	protected int ancho = 32;
	protected int alto = 32;
	protected Observer observer;
	
	protected Entidad(Sprite sprite, int x, float y) {
		this.sprite = sprite;
		this.x = x;
		this.y = y;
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
	
	public void registrarObserver(Observer observer) {
		this.observer = observer;
	}

}
