package Vistas;

import java.io.Serializable;

public class PuntosJugador implements Serializable, Comparable<PuntosJugador>{
    protected Integer puntaje;
    protected String nombre; 
    public PuntosJugador(String n, Integer p){
        nombre = n;
        puntaje = p;
    }

    public int getPuntaje(){
        return puntaje;
    }
    public String getNombre(){
        return nombre;
    }
    

    @Override
    public int compareTo(PuntosJugador arg0) {
        return this.puntaje.compareTo(arg0.getPuntaje());
    }
}
