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
	protected boolean enElAire = false;
	protected boolean enElSuelo = false;
	
	
	public Jugador(Sprite sprite, int x, int y, Partida partida) {
		super(sprite, x, y);
		posicionX = x;
		posicionY = y;
		puntaje = 0;
		//alturaSuelo = y;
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
	
	public void setEnElAire(boolean a){
		enElAire = a;
	}

	public void setEnElSuelo(boolean s){
		enElAire = s;
	}

	public boolean getEnElAire(){
		return enElAire;
	}

	public boolean getEnElSuelo(){
		return enElSuelo;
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
		gravedad();
	}

	@Override
	public void setPosX(int pos) {
		posicionX = pos;
	}

	public void setPosY(float pos){
		posicionY = pos;
	}
	
	public void render(Graphics g){
		g.setColor(Color.RED);
		g.fillRect((int)getPosX(), (int)getPosY(), ancho, alto);
		showBounds(g);
	}

	public Rectangle getBounds(){
		return new Rectangle((int)(getPosX() + ancho/2 - ancho/4),
		 					(int)(getPosY() + alto/2),
							ancho/2,
		   					alto/2);
	}

	public Rectangle getBoundsTop(){
		return new Rectangle(posicionX + 8,
							(int)posicionY,
							ancho/2,
							alto/2);
	}

	public Rectangle getBoundsRight(){
		return new Rectangle((int) getPosX() + ancho-5,
							(int) getPosY()+5,
							5,
							alto-10);
	}

	public Rectangle getBoundsLeft(){
		return new Rectangle(posicionX,
							(int)posicionY + 4 ,
							4,
							alto - 10);
	}

	public Rectangle getBoundsBottom(){
		return new Rectangle(posicionX + 8,
							(int)posicionY + (alto/2),
							16,
							alto/2);
	}

	private void showBounds(Graphics g){
		Graphics2D g2d = (Graphics2D) g;

		g.setColor(Color.RED);
		g2d.draw(getBounds());
		g2d.draw(getBoundsTop());
		g2d.draw(getBoundsRight());
		g2d.draw(getBoundsLeft());
	}

	public synchronized void detectarColision(){
		List<EntidadEstatica> bloques = partida.getBloques();

		for (EntidadEstatica bloque : bloques){
			if (this.getBoundsRight().intersects(bloque.getBoundsLeft())){
				this.setPosX(bloque.getPosX() - ancho );
			}

			if (this.getBoundsLeft().intersects(bloque.getBoundsRight())){
				this.setPosX(bloque.getPosX() + ancho );
			}
			
			if (this.getBoundsBottom().intersects(bloque.getBoundsTop())){
				this.setPosY(bloque.getPosY() - alto);
				velocidadY = 0;
				enElSuelo = true;
				enElAire = false;
			}

			if (this.getBoundsTop().intersects(bloque.getBoundsBottom())){
				this.setPosY(bloque.getPosY() + alto);
				velocidadY = 0;
			}
		}
	}

    public void setPartida(Partida partida) {
		this.partida = partida;
    }
	

	
	public int getPosicionX() {
			return posicionX;
		}
	
}