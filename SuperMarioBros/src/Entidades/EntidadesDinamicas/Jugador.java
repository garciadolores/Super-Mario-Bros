package Entidades.EntidadesDinamicas;

import Fabricas.Sprite;
import Juego.EntidadJugador;
import Vistas.Observer;
import java.awt.Graphics;

public class Jugador extends EntidadDinamica implements EntidadJugador{

	protected int puntaje;
	protected Observer observer;
	protected int posicionX;
	protected float posicionY;
	protected int velocidadX;
	protected float velocidadY;
	
	private int alturaSuelo;
	
	
	public Jugador(Sprite sprite, int x, int y) {
		super(sprite, x, y);
		posicionX = x;
		posicionY = y;
		puntaje = 0;
		alturaSuelo = y;
	}

	public void registrarObserver(Observer observerJugador) {
		observer = observerJugador;
	}

	public int getPosX() {
		return posicionX;
	}

	
	public float getPosY() {
		return posicionY;
	}

	public int getPuntaje() {
		return puntaje;
	}

	public int getVelocidadX() {
		return velocidadX;
	}

	public float getVelocidadY(){
		return velocidadY;
	}

	public void setVelX(int velX){
		velocidadX = velX;
	}

	public void setVelY(float velY){
		velocidadY = velY;
	}

	public Sprite getSprite() {
		return sprite;
	}
	
	public void gravedad(){
		setVelY(velocidadY + 0.5f);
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
		posicionX = (getVelocidadX() + posicionX); 
		posicionY = (int) (getVelocidadY() + posicionY);
		this.observer.actualizar();
		//Hasta que no este implementada las colisiones no hay gravedad
		if(posicionY < alturaSuelo) {
			gravedad();
		}else {
			velocidadY = 0;
			posicionY = alturaSuelo;
		}
	}

	public void render(Graphics g){

	}

	@Override
	public void setPosX(int pos) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'setPosX'");
	}

}