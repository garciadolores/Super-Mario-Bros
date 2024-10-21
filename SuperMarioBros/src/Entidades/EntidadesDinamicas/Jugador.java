package Entidades.EntidadesDinamicas;

import Entidades.EntidadesEstaticas.EntidadEstatica;
import Fabricas.Sprite;
import Juego.EntidadJugador;
import Juego.Partida;
import Vistas.Observer;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.List;

public class Jugador extends EntidadDinamica implements EntidadJugador{

	protected int puntaje;
	protected Observer observer;
	protected int posicionX;
	protected float posicionY;
	protected int velocidadX;
	protected float velocidadY;
	protected Partida partida;
	protected boolean colisiono = false;
	protected boolean colisionoD = false;
	protected boolean colisionoI = false;
	private int alturaSuelo;
	
	
	public Jugador(Sprite sprite, int x, int y, Partida partida) {
		super(sprite, x, y);
		posicionX = x;
		posicionY = y;
		puntaje = 0;
		alturaSuelo = y;
		this.partida = partida;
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
		detectarColision();
		//Hasta que no este implementada las colisiones no hay gravedad
		if(posicionY < alturaSuelo) {
			gravedad();
		}else {
			velocidadY = 0;
			posicionY = alturaSuelo;
		}
	}

	@Override
	public void setPosX(int pos) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'setPosX'");
	}
	
	public void render(Graphics g){
		g.setColor(Color.RED);
		g.fillRect((int)getPosX(), (int)getPosY(), 32, 32);
		showBounds(g);
	}

	public Rectangle getBounds(){
		return new Rectangle((int)(getPosX() + 32/2 - 32/4),
		 					(int)(getPosY() + 32/2),
							32/2,
		   					32/2);
	}

	public Rectangle getBoundsTop(){
		return new Rectangle((int) (getPosX() + 32/2 - 32/4),
							(int) getPosY(),
							32/2,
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

	public boolean colisiono(){
		return colisiono;
	}

	public boolean colisionDerecha(){
		return colisionoD;
	}

	public boolean colisionIzquierda(){
		return colisionoI;
	}

	public void setColisionDerecha(boolean c){
		colisionoD = c;
	}

	public synchronized void detectarColision(){
		List<EntidadEstatica> bloques = partida.getBloques();

		for (EntidadEstatica bloque : bloques){
			if (this.getBoundsRight().intersects(bloque.getBoundsLeft())){
				colisionoD = true;
			} else if (this.getBoundsLeft().intersects(bloque.getBoundsRight())){
				colisionoI = true;
			}
		}
	}

    public void setPartida(Partida partida) {
		this.partida = partida;
    }

}