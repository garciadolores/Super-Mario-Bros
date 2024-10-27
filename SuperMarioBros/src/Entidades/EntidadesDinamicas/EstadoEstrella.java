package Entidades.EntidadesDinamicas;



import Entidades.EntidadesDinamicas.Enemigos.BuzzyBeetle;
import Entidades.EntidadesDinamicas.Enemigos.Goomba;
import Entidades.EntidadesDinamicas.Enemigos.KoopaTroopa;
import Entidades.EntidadesDinamicas.Enemigos.Lakitu;
import Entidades.EntidadesDinamicas.Enemigos.PiranhaPlant;
import Entidades.EntidadesDinamicas.Enemigos.Spiny;
import Entidades.EntidadesDinamicas.PowerUps.ChampinonVerde;
import Entidades.EntidadesDinamicas.PowerUps.Estrella;
import Entidades.EntidadesDinamicas.PowerUps.FlorDeFuego;
import Entidades.EntidadesDinamicas.PowerUps.Moneda;
import Entidades.EntidadesDinamicas.PowerUps.SuperChampinon;
import Fabricas.Sprite;
import java.util.Timer;
import java.util.TimerTask;

public class EstadoEstrella implements Jugador.EstadosMario {

    private Jugador jugador;
    private Timer timer;

    public EstadoEstrella(Jugador jugador) {
        this.jugador = jugador;
        iniciarTemporizador();
    }


    private void iniciarTemporizador() {
        timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
            	cambiarAEstadoAnterior();  
            }

			private void cambiarAEstadoAnterior() {
				jugador.cambiarEstadoActual(jugador.getEstadoAnterior());  // Cambia el estado de Mario a normal
		        timer.cancel();  // Cancela el temporizador
		        jugador.getObserver().actualizar();
				
			}
        }, 5000); 
    }


    public void consumirEstrella(Estrella estrella) {
        jugador.sumarPuntos(35);
    }


    public void consumirSuperChampinon(SuperChampinon superChampi) {
        jugador.sumarPuntos(50);
    }


    public void consumirChampinonVerde(ChampinonVerde champiVerde) {
        jugador.sumarVida();
        jugador.sumarPuntos(100);
    }


    public void consumirFlorDeFuego(FlorDeFuego flor) {
        jugador.sumarPuntos(30);
    }


    public void consumirMoneda(Moneda moneda) {
        jugador.sumarMoneda();
        jugador.sumarPuntos(5);
    }

	public void setSpriteMoviendoseADerecha() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Estrella/MarioDerechaInvencible.gif"));
	}
	
	public void setSpriteEstaticoDerecha() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Estrella/MarioInvencible.gif"));
	}

	public void setSpriteMoviendoseAIzquierda() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Estrella/MarioIzquierdaInvencible.gif"));
	}

	public void setSpriteEstaticoIzquierda() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Estrella/MarioInvencibleIzquierdaEstatico.gif"));
	}

	public void setSpriteSaltando() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Estrella/MarioInvencibleSaltandoDerecha.gif"));
	}

	@Override
	public void setSpriteSaltandoIzquierda() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Estrella/MarioInvencibleSaltandoIzquierda.gif"));
	}


    @Override
    public void recibirDanio(Goomba goomba) {
        //Los enemigos reciben daño
    }


    @Override
    public void recibirDanio(KoopaTroopa koopa) {
        //Los enemigos reciben daño
    }


    @Override
    public void recibirDanio(Lakitu lakitu) {
        //Los enemigos reciben daño
    }


    @Override
    public void recibirDanio(PiranhaPlant plant) {
        //Los enemigos reciben daño
    }


    @Override
    public void recibirDanio(Spiny spiny) {
       //Los enemigos reciben daño
    }


    @Override
    public void recibirDanio(BuzzyBeetle buzzyBeetle) {
        //Los enemigos reciben daño
    }
}