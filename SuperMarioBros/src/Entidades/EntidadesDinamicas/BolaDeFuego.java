package Entidades.EntidadesDinamicas;

import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Vistas.Observer;
import java.awt.Rectangle;

public class BolaDeFuego extends EntidadDinamica{
    Observer observer;
    AbstractFactory factory;
    private int velocidadX = 6;
    private float velocidadY = 1;
    private int posXInicial;
    private boolean direccion;

    public BolaDeFuego(Sprite sprite, int x, int y, boolean direccion){
        super(sprite, x, y);
        alto = 8;
        ancho = 8;
        this.direccion = direccion;
        if(!direccion){
            velocidadX *= -1;
        }
        posXInicial = x;
    }
    @Override
    public int getPosX() {
        return x;
    }

    @Override
    public float getPosY() {
        return y;
    }

    public void setVelY(float velY){
        velocidadY = velY;
    }

    @Override
    public void setObserver(Observer observerEntidad) {
        observer = observerEntidad;
    }

    public Observer getObserver(){
        return observer;
    }

    private void gravedad(){
        velocidadY += 0.5f;
    }

    public int getPosXInicial() {
        return posXInicial;
    }

    public int getVelocidadX() {
        return velocidadX;
    }

    public void tick(){
        x += velocidadX;
        y += velocidadY;

        if(velocidadY < 3){
            gravedad();
        }

        this.observer.actualizar();
    }

    public Rectangle getBounds(){
        return new Rectangle(x,(int)y,16,16);
    }
    
    public Rectangle getBoundsLateral(){
        return new Rectangle(x-1,(int)y+4,14,8);
    }
}
