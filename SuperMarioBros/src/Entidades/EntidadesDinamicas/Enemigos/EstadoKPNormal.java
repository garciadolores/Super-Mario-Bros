package Entidades.EntidadesDinamicas.Enemigos;

public class EstadoKPNormal implements KoopaTroopa.EstadosKoopaTroopa {

    private KoopaTroopa koopaTroopa;

    public EstadoKPNormal(KoopaTroopa koopaTroopa) {
        this.koopaTroopa = koopaTroopa;
    }

    public String stringSprite() {
        if (koopaTroopa.velocidadX == 1) {
            return "KPMoviendoseADerecha.gif";

        } else {
            return "KPMoviendoseAIzquierda.gif";
        }
    }
}