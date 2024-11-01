package Entidades.EntidadesDinamicas;

import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Vistas.Observer;
import java.awt.Rectangle;

public class BolaDeFuego extends EntidadDinamica{
    Observer observer;
    AbstractFactory factory;
    private int velocidadX = 7;
    private boolean direccion;

    public BolaDeFuego(Sprite sprite, int x, int y, boolean direccion){
        super(sprite, x, y);
        alto = 8;
        ancho = 8;
        this.direccion = direccion;
        if(!direccion){
            velocidadX *= -1;
        }
    }
    @Override
    public int getPosX() {
        return x;
    }

    @Override
    public float getPosY() {
        return y;
    }

    @Override
    public void setObserver(Observer observerEntidad) {
        observer = observerEntidad;
    }

    public Observer getObserver(){
        return observer;
    }

    public void tick(){
        x += velocidadX;

        this.observer.actualizar();
    }

    public Rectangle getBounds(){
        return new Rectangle(x,(int)y,8,8);
    }
    
    public Rectangle getBoundsLateral(){
        return new Rectangle(x-1,(int)y+1,10,6);
    }
}
