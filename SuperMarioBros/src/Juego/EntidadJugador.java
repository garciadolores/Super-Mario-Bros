package Juego;

import java.awt.Graphics;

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
    public void tick();
    public void render(Graphics g);
}
