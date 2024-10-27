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

public class EstadoSuperMarioInvencible implements Jugador.EstadosMario{
	
	private Jugador jugador;
	private Timer timer;
	
	public EstadoSuperMarioInvencible(Jugador jugador) {
		this.jugador = jugador;
		jugador.cambiarAlto(59);
		jugador.cambiarAncho(36);
		iniciarTemporizador();
	}
	
    private void iniciarTemporizador() {
        timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
            	cambiarAEstadoAnterior();  
            }
        }, 5000); 
    }

    private void cambiarAEstadoAnterior() {
        jugador.cambiarEstadoActual(jugador.getEstadoAnterior());  // Cambia el estado de Mario a normal
        timer.cancel();  // Cancela el temporizador
        jugador.getObserver().actualizar();
    }
	
	
	public void consumirEstrella(Estrella estrella) {
		jugador.sumarPuntos(35);
		toString();
	}


	public void consumirSuperChampinon(SuperChampinon superChampi) {
		jugador.sumarPuntos(50);
		
	}


	public void consumirChampinonVerde(ChampinonVerde champiVerde) {
		jugador.sumarVida();
	}


	public void consumirFlorDeFuego(FlorDeFuego flor) {
		jugador.sumarPuntos(30);
		
	}


	public void consumirMoneda(Moneda moneda) {
		jugador.sumarMoneda();
	}

	@Override
	public void setSpriteMoviendoseADerecha() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Estrella/SuperMarioInvencibleDerecha.gif"));
		
	}

	@Override
	public void setSpriteMoviendoseAIzquierda() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Estrella/SuperMarioInvencibleIzquierda.gif"));
		
	}

	@Override
	public void setSpriteEstaticoDerecha() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Estrella/SuperMarioInvencibleEstaticoDerecha.gif"));
		
	}

	@Override
	public void setSpriteEstaticoIzquierda() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Estrella/SuperMarioInvencibleEstaticoIzquierda.gif"));
		
	}

	@Override
	public void setSpriteSaltando() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Estrella/SuperMarioInvencibleSaltandoDerecha.gif"));
		
	}

	@Override
	public void setSpriteSaltandoIzquierda() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Estrella/SuperMarioInvencibleSaltandoIzquierda.gif"));
		
	}

	@Override
	public void recibirDanio(Goomba goomba) {
		//Los enemigos mueren
	}

	@Override
	public void recibirDanio(KoopaTroopa koopa) {
		//Los enemigos mueren
	}

	@Override
	public void recibirDanio(Lakitu lakitu) {
		//Los enemigos mueren
	}

	@Override
	public void recibirDanio(PiranhaPlant plant) {
		//Los enemigos mueren
	}

	@Override
	public void recibirDanio(Spiny spiny) {
		//Los enemigos mueren
	}

	@Override
	public void recibirDanio(BuzzyBeetle buzzyBeetle) {
		//Los enemigos mueren
	}
}
