package Vistas;

import java.io.Serializable;

public class PuntosJugador implements Serializable, Comparable<PuntosJugador>{
    protected Integer puntaje;
    public PuntosJugador(Integer p){
        puntaje=p;
    }

    public int getPuntaje(){
        return puntaje;
    }

    @Override
    public int compareTo(PuntosJugador arg0) {
        return this.puntaje.compareTo(arg0.getPuntaje());
    }
}
