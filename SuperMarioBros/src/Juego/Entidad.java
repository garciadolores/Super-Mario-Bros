package Juego;

import Fabricas.Sprite;
import Vistas.Observer;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public abstract class Entidad implements EntidadLogica {
	
	protected Sprite sprite;
	protected int x;
	protected float y;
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

	public Rectangle getBounds(){
		return new Rectangle((int)(getPosX()),
		 					(int)(getPosY()),
							32,
		   					32);
	}

	public Rectangle getBoundsTop(){
		return new Rectangle((int) (getPosX() + 32/2 - 32/4),
							(int) getPosY(),
							32/2,
							32/2);
	}
	
	public Rectangle getBoundsBottom(){
		return new Rectangle((int)(getPosX() + 8),
							(int)(getPosY() + (32/2)),
							16,
							32/2);
	}

	public Rectangle getBoundsRight(){
		return new Rectangle((int) getPosX() + 32-5,
							(int) getPosY()+5,
							5,
							32-10);
	}

	public Rectangle getBoundsLeft(){
		return new Rectangle((int) getPosX(),
							(int) getPosY() + 5,
							5,
							32-10);
	}

	private void showBounds(Graphics g){
		Graphics2D g2d = (Graphics2D) g;

		g.setColor(Color.RED);
		g2d.draw(getBounds());
		g2d.draw(getBoundsTop());
		g2d.draw(getBoundsRight());
		g2d.draw(getBoundsLeft());
	}

}
