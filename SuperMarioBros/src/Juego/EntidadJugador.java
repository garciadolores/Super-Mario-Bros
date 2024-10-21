package Juego;

public interface EntidadJugador extends EntidadLogica{
	public int getPuntaje();
	public int getVelocidadX();
	public float getVelocidadY();
	public void setVelX(int velX);
	public void setVelY(float velY);
    @Override
	public int getPosX();
    @Override
	public float getPosY();
	public void setPosX(int pos);
	public void setSpriteDerecha();
	public void setSpriteEstaticoDerecha();
	public void setSpriteIzquierda();
	public void setSpriteEstaticoIzquierda();
	public void setSpriteSaltando();
}
