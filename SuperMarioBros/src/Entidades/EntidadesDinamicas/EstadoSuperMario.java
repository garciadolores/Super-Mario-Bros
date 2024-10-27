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

public class EstadoSuperMario implements Jugador.EstadosMario {

	private Jugador jugador;

	public EstadoSuperMario(Jugador jugador) {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/SuperMario/TransformacionASuperMario.gif"));
		this.jugador = jugador;
	}

	
	public void consumirEstrella(Estrella estrella) {
		jugador.cambiarEstadoActual(new EstadoSuperMarioInvencible(jugador));
		jugador.sumarPuntos(30);
		
	}

	
	public void consumirSuperChampinon(SuperChampinon superChampi) {
		jugador.sumarPuntos(50);
	}

	
	public void consumirChampinonVerde(ChampinonVerde champiVerde) {
		jugador.sumarVida();
		jugador.sumarPuntos(100);
	}

	
	public void consumirFlorDeFuego(FlorDeFuego flor) {
		jugador.cambiarEstadoActual(new EstadoFlorDeFuego(jugador));
		jugador.cambiarAlto(59);
		jugador.cambiarAncho(36);
		jugador.sumarPuntos(30);
	}

	public void consumirMoneda(Moneda moneda) {
		jugador.sumarMoneda();
		jugador.sumarPuntos(5);
	}

	public void setSpriteMoviendoseADerecha() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/SuperMario/superMarioDerecha.gif"));
	}

	public void setSpriteEstaticoDerecha() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/SuperMario/superMarioDerecha.png"));
	}

	public void setSpriteMoviendoseAIzquierda() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/SuperMario/superMarioIzquierda.gif"));
	}

	public void setSpriteEstaticoIzquierda() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/SuperMario/superMarioIzquierda.png"));
	}

	public void setSpriteSaltando() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/SuperMario/superMarioSaltandoDerecha.png"));
	}

	@Override
	public void setSpriteSaltandoIzquierda() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/SuperMario/superMarioSaltandoIzquierda.png"));
	}


	@Override
	public void recibirDanio(Goomba goomba) {
		jugador.cambiarEstadoActual(new EstadoMarioNormal(jugador));
		jugador.serInvencible();
	}


	@Override
	public void recibirDanio(KoopaTroopa koopa) {
		jugador.cambiarEstadoActual(new EstadoMarioNormal(jugador));
		jugador.serInvencible();
	}


	@Override
	public void recibirDanio(Lakitu lakitu) {
		jugador.cambiarEstadoActual(new EstadoMarioNormal(jugador));
		jugador.serInvencible();
	}


	@Override
	public void recibirDanio(PiranhaPlant plant) {
		jugador.cambiarEstadoActual(new EstadoMarioNormal(jugador));
		jugador.serInvencible();
	}


	@Override
	public void recibirDanio(Spiny spiny) {
		jugador.cambiarEstadoActual(new EstadoMarioNormal(jugador));
		jugador.serInvencible();
	}

	@Override
	public void recibirDanio(BuzzyBeetle buzzyBeetle) {
		jugador.cambiarEstadoActual(new EstadoMarioNormal(jugador));
		jugador.serInvencible();
	}
}