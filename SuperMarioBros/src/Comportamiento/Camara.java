package Comportamiento;

import Juego.Entidad;
import Vistas.ConstantesVistas;

public class Camara {
    protected int x, y;

    public Camara(int x, int y){
        this.x = x;
        this.y = y;
    }

    public void tick(Entidad jugador){
        x = -jugador.getPosX() + ConstantesVistas.VENTANA_ANCHO/2;
    }

    public void setX(int x){
        this.x = x;
    }

    public void setY(int y){
        this.y = y;
    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }
}
