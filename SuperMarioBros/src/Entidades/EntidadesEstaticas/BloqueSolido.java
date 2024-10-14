package Entidades.EntidadesEstaticas;

import Fabricas.AbstractFactory;
import Fabricas.Sprite;
<<<<<<< HEAD
=======
import Juego.Entidad;
import Vistas.Observer;
>>>>>>> bf22cd939c34c38ba0a9508eb698de132bf3574f

public class BloqueSolido extends EntidadEstatica{
	protected Observer observer;
	protected int posicionX;
	protected int posicionY;
	protected AbstractFactory fabrica;
	
	public BloqueSolido(Sprite sprite, int x, int y, AbstractFactory factory) {
		super(sprite, x, y);
		posicionX = x;
		posicionY = y;
		fabrica = factory;
	}

	@Override
	public Sprite getSprite() {
		return new Sprite("/ImagenesEntidades/"+fabrica.toString()+"/Bloques/BloqueSolido.png");
	}

	@Override
	public int getPosX() {
		return posicionX;
	}

	@Override
	public int getPosY() {
		return posicionY;
	}

}
