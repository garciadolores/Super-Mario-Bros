package Juego;
import java.io.Serializable;
import Entidades.EntidadesDinamicas.Jugador;
import Vistas.ClasePrueba;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class TopJugadores implements Serializable{
    private List<ClasePrueba> ranking;

    public TopJugadores(){
        this.ranking = new ArrayList<ClasePrueba>();
    }

    public void agregarJugadorRanking(ClasePrueba j){
        this.ranking.add(j);
    }

    public void imprimirJugadores(){
        Collections.sort(this.ranking, Collections.reverseOrder());
        System.out.println();
        System.out.println("Mejores jugadores");
        int i = 0;
        for(ClasePrueba j : this.ranking){
            System.out.println("jugador "+i+j.getPuntaje()); //falta referencia el nombre del jugador
        }
    }

    public List<ClasePrueba> getRanking(){
        return ranking;
    }

    public void acomodar(){
        Collections.sort(this.ranking, Collections.reverseOrder());
    }
}
