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

public class EstadoMarioNormal implements Jugador.EstadosMario {
	
	private Jugador jugador;
	
	public EstadoMarioNormal(Jugador jugador) {
		this.jugador = jugador;
		jugador.cambiarAlto(32);
		jugador.cambiarAncho(32);
	}

	
	public void consumirEstrella(Estrella estrella) {
		jugador.cambiarEstadoActual(new EstadoEstrella(jugador));
		jugador.sumarPuntos(20);
	}

	
	public void consumirSuperChampinon(SuperChampinon superChampi) {
		jugador.cambiarEstadoActual(new EstadoSuperMario(jugador));
		jugador.cambiarAlto(59);
		jugador.cambiarAncho(36);
		jugador.sumarPuntos(10);
	}

	
	public void consumirChampinonVerde(ChampinonVerde champiVerde) {
		jugador.sumarVida();
		jugador.sumarPuntos(100);
	}

	
	public void consumirFlorDeFuego(FlorDeFuego flor) {
		jugador.cambiarEstadoActual(new EstadoFlorDeFuego(jugador));
		jugador.cambiarAlto(59);
		jugador.cambiarAncho(36);
		jugador.sumarPuntos(5);
	}
	
	
	public void consumirMoneda(Moneda moneda) {
		jugador.sumarMoneda();
		jugador.sumarPuntos(5);
	}

	
	public void setSpriteMoviendoseADerecha() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Normal/derecha.gif"));
	}
	
	public void setSpriteMoviendoseAIzquierda() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Normal/izquierda.gif"));
	}
	
	public void setSpriteEstaticoDerecha() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Normal/MarioDerecha.png"));
	}

	public void setSpriteEstaticoIzquierda() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Normal/MarioIzquierda.png"));
	}
	
	public void setSpriteSaltando() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Normal/MarioSaltando.png"));
	}
	
	public void setSpriteSaltandoIzquierda() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/Normal/MarioSaltandoIzquierda.png"));
	}


	@Override
	public void recibirDanio(Goomba goomba) {
		jugador.morirConRetraso();
		jugador.resetearPosicion();
	}


	@Override
	public void recibirDanio(KoopaTroopa koopa) {
		jugador.morirConRetraso();
		jugador.resetearPosicion();
	}


	@Override
	public void recibirDanio(Lakitu lakitu) {
		jugador.morirConRetraso();
		jugador.resetearPosicion();
	}


	@Override
	public void recibirDanio(PiranhaPlant plant) {
		jugador.morirConRetraso();
		jugador.resetearPosicion();
	}


	@Override
	public void recibirDanio(Spiny spiny) {
		jugador.morirConRetraso();
		jugador.resetearPosicion();
	}


	@Override
	public void recibirDanio(BuzzyBeetle buzzyBeetle) {
		jugador.morirConRetraso();
		jugador.resetearPosicion();
	}
}
