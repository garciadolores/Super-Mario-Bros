package Entidades.EntidadesDinamicas.Enemigos;

import Fabricas.Sprite;
import Vistas.Observer;
import Vistas.ObserverEntidades;

public class EstadoKPNormal implements KoopaTroopa.EstadosKoopaTroopa {

    private KoopaTroopa koopaTroopa;

    public EstadoKPNormal(KoopaTroopa koopaTroopa) {
        this.koopaTroopa = koopaTroopa;
        // koopaTroopa.tick();
    }

    @Override
    public void tick() {
        // Mover en base a la velocidad y la dirección
        cambiarDireccion();
        koopaTroopa.posicionX += koopaTroopa.velocidadX;
        koopaTroopa.posicionY += koopaTroopa.velocidadY;

        if (koopaTroopa.getVelocidadX() > 0) {
            setSpriteMoviendoseADerecha();
        } else {
            setSpriteMoviendoseAIzquierda();
        }

        // Actualizar observadores (UI, etc.)
        koopaTroopa.getObserver().actualizar();

    }

    public void cambiarDireccion() {
        int rango = 32;
        int recorrido = Math.abs(koopaTroopa.posicionInicial - koopaTroopa.posicionX);

        if (recorrido > rango) {
            koopaTroopa.velocidadX *= -1; // Cambia la dirección en X cuando colisiona

        }

    }

    public void setSpriteMoviendoseADerecha() {
        koopaTroopa.setSprite(new Sprite("/ImagenesEntidades/Mario/EstadosKP/KPMoviendoseADerecha.gif"));
    }

    public void setSpriteMoviendoseAIzquierda() {
        koopaTroopa.setSprite(new Sprite("/ImagenesEntidades/Mario/EstadosKP/KPMoviendoseAIzquierda.gif"));
    }
}
