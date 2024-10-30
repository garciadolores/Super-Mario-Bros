package Entidades.EntidadesDinamicas;

import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Vistas.Observer;

public class BolaDeFuego extends EntidadDinamica{
    Observer observer;
    AbstractFactory factory;
    

    public BolaDeFuego(Sprite sprite, int x, int y){
        super(sprite, x, y);
        alto = 16;
        ancho = 16;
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
    
}
