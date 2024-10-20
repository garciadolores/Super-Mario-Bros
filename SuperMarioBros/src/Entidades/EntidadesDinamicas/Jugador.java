package Entidades.EntidadesDinamicas;

import Fabricas.Sprite;
import Juego.EntidadJugador;
import Vistas.Observer;
import java.awt.Graphics;

public class Jugador extends EntidadDinamica implements EntidadJugador{

	protected int puntaje;
	protected Observer observer;
	protected int posicionX;
	protected int posicionY;
	protected int velocidadX, velocidadY;
	
	public Jugador(Sprite sprite, int x, int y) {
		super(sprite, x, y);
		posicionX = x;
		posicionY = y;
		puntaje = 0;
		//this.handler = handler;
	}

	public void registrarObserver(Observer observerJugador) {
		observer = observerJugador;
	}

	public int getPosX() {
		return posicionX;
	}

	public int getPosY() {
		return posicionY;
	}

	public int getPuntaje() {
		return puntaje;
	}

	public int getVelocidadX() {
		return velocidadX;
	}

	public int getVelocidadY(){
		return velocidadY;
	}

	public void setVelX(int velX){
		velocidadX += velX;
	}

	public void setVelY(int velY){
		velocidadY += velY;
	}

	public Sprite getSprite() {
		return sprite;
	}
	
	public void gravedad(){
		velocidadY += 0.5f;
	}
	
	public void setSpriteDerecha() {
		sprite = new Sprite("/ImagenesEntidades/Mario/derecha.gif");
	}
	
	public void setSpriteEstaticoDerecha() {
		sprite = new Sprite("/ImagenesEntidades/Mario/MarioDerecha.png");
	}
	
	public void setSpriteIzquierda() {
		sprite = new Sprite("/ImagenesEntidades/Mario/izquierda.gif");
	}
	
	public void setSpriteEstaticoIzquierda() {
		sprite = new Sprite("/ImagenesEntidades/Mario/MarioIzquierda.png");
	}
	
	public void setSpriteSaltando() {
		sprite = new Sprite("/ImagenesEntidades/Mario/MarioSaltando.png");
	}

	public void tick(){
		setX(getVelocidadX()+getPosX());
		setY(getVelocidadY()+getPosY());
		gravedad();
	}

	public void render(Graphics g){

	}

	@Override
	public void setPosX(int pos) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'setPosX'");
	}

}