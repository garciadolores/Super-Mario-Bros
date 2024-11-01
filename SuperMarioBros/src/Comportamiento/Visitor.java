package Comportamiento;

import Entidades.EntidadesDinamicas.BolaDeFuego;
import Entidades.EntidadesDinamicas.Jugador;

public interface Visitor {
    void visitar(Jugador jugador);
    void visitar(BolaDeFuego bola);
}

