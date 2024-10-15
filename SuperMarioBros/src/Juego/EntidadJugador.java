package Juego;

public interface EntidadJugador extends EntidadLogica{
	public int getPuntaje();
	public int getVelocidadX();
	public int getVelocidadY();
	public void setVelX(int velX);
	public void setVelY(int velY);
    @Override
	public int getPosX();
    @Override
	public int getPosY();
	public void setPosX(int pos);
}
