package Entidades.EntidadesEstaticas;

import Entidades.EntidadesDinamicas.Enemigos.BuzzyBeetle;
import Entidades.EntidadesDinamicas.Enemigos.Goomba;
import Entidades.EntidadesDinamicas.Enemigos.KoopaTroopa;
import Entidades.EntidadesDinamicas.Enemigos.Lakitu;
import Entidades.EntidadesDinamicas.Enemigos.PiranhaPlant;
import Entidades.EntidadesDinamicas.Enemigos.Spiny;
import Entidades.EntidadesDinamicas.Jugador;
import Fabricas.Sprite;
import Juego.Entidad;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public abstract class EntidadEstatica extends Entidad {


	protected int posicionX;
	protected float posicionY;

	protected EntidadEstatica(Sprite sprite, int x, int y) {
		super(sprite, x, y);
	}

	/*
	public int getPosX() {
		return posicionX;
	}

	public float getPosY() {
		return posicionY;
	}
	*/
	

	public Rectangle getBounds(){
		return new Rectangle((int)getPosX(),
		 					(int)(getPosY() ),
							ancho,
		   					alto);
	}

	public Rectangle getBoundsTop() {
		return new Rectangle((int) (getPosX()), // + 32/4),
				(int) getPosY(),
				ancho, /// 2,
				alto);/// 2);
	}

	public Rectangle getBoundsRight() {
		return new Rectangle((int) getPosX() + 7 * ancho / 8, //controlar el 7
				(int) getPosY() + alto / 4,
				ancho / 8,
				alto / 2);
	}

	public Rectangle getBoundsLeft() {
		return new Rectangle((int) getPosX(),
				(int) getPosY() + alto / 4,
				ancho / 8,
				alto / 2);
	}

	public Rectangle getBoundsBottom() {
		return new Rectangle((int) getPosX() + ancho / 4,
				(int) getPosY() + alto - alto / 4,
				ancho / 2,
				alto / 4);
	}

	private void showBounds(Graphics g) {
		Graphics2D g2d = (Graphics2D) g;

		g.setColor(Color.RED);
		g2d.draw(getBounds());
		g2d.draw(getBoundsTop());
		g2d.draw(getBoundsRight());
		g2d.draw(getBoundsLeft());
	}

    public abstract void visitar(Jugador jugador);

	public abstract void tocar(BuzzyBeetle buzzyBeetle);

	public abstract void tocar(Goomba goomba);

	public abstract void tocar(KoopaTroopa koopa);

	public abstract void tocar(Lakitu lakitu);

	public abstract void tocar(PiranhaPlant plant);

	public abstract void tocar(Spiny spiny);

	

}
