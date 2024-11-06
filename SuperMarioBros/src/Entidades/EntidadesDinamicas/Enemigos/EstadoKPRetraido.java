package Entidades.EntidadesDinamicas.Enemigos;

import Fabricas.Sprite;

public class EstadoKPRetraido implements KoopaTroopa.EstadosKoopaTroopa {

    private KoopaTroopa koopaTroopa;

    public EstadoKPRetraido(KoopaTroopa koopaTroopa) {
        this.koopaTroopa = koopaTroopa;
    }

    public String stringSprite() {
        return "KPRetraido.png";
    }
}