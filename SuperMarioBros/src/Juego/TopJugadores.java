package Juego;
import java.io.Serializable;
import Entidades.EntidadesDinamicas.Jugador;
import Vistas.PanelPantallaNombre;
import Vistas.PuntosJugador;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class TopJugadores implements Serializable{
    private List<PuntosJugador> ranking;
    protected PanelPantallaNombre nombre;

    public TopJugadores(){
        this.ranking = new ArrayList<PuntosJugador>();
    }

    public void agregarJugadorRanking(PuntosJugador j){
        this.ranking.add(j);
    }

    public void imprimirJugadores(){
        Collections.sort(this.ranking, Collections.reverseOrder());
        System.out.println();
        System.out.println("Mejores jugadores");
        int i = 0;
        //String NomJugador = nombre.getNombreJugador();
        for(PuntosJugador j : this.ranking){
            System.out.println(" Nombre: "+i+j.getPuntaje()); //falta referencia el nombre del jugador
        }
    }

    public List<PuntosJugador> getRanking(){
        return ranking;
    }

    public void acomodar(){
        Collections.sort(this.ranking, Collections.reverseOrder());
    }
}
