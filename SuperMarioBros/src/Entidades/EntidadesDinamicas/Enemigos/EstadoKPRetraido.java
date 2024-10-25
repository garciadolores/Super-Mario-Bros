package Entidades.EntidadesDinamicas.Enemigos;

import Fabricas.Sprite;

public class EstadoKPRetraido implements KoopaTroopa.EstadosKoopaTroopa {

    private KoopaTroopa koopaTroopa;

    public EstadoKPRetraido(KoopaTroopa koopaTroopa) {
        this.koopaTroopa = koopaTroopa;
    }

    public void tick() {

        // Se detiene su velocidad
        koopaTroopa.velocidadX = 0;
        koopaTroopa.velocidadY = 0;

        // Si es golpeado debo actualizar su direccion (dependiendo desde donde sea
        // colisionado)
        // cambiarDireccion();

        // Actualizar observadores (UI, etc.)
        koopaTroopa.getObserver().actualizar();

    }

    public void setSpriteRetraido() {
        koopaTroopa.setSprite(new Sprite("/ImagenesEntidades/Mario/EstadosKP/KPRetraido.png"));
    }

}
