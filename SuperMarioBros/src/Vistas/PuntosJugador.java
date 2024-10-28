package Vistas;

import java.io.Serializable;

public class PuntosJugador implements Serializable, Comparable<ClasePrueba>{
    protected Integer puntaje;
    public ClasePrueba(Integer p){
        puntaje=p;
    }

    public int getPuntaje(){
        return puntaje;
    }

    @Override
    public int compareTo(ClasePrueba arg0) {
        return this.puntaje.compareTo(arg0.getPuntaje());
    }
}
