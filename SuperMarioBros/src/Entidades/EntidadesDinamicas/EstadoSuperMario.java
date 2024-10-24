package Entidades.EntidadesDinamicas;

import Entidades.EntidadesDinamicas.PowerUps.ChampinonVerde;
import Entidades.EntidadesDinamicas.PowerUps.Estrella;
import Entidades.EntidadesDinamicas.PowerUps.FlorDeFuego;
import Entidades.EntidadesDinamicas.PowerUps.Moneda;
import Entidades.EntidadesDinamicas.PowerUps.SuperChampinon;
import Fabricas.Sprite;

public class EstadoSuperMario implements Jugador.EstadosMario {
	
	private Jugador jugador;
	
	public EstadoSuperMario(Jugador jugador) {
		this.jugador = jugador;
	}

	@Override
	public void consumirEstrella(Estrella estrella) {
		jugador.cambiarEstado(new EstadoEstrella(jugador));
		jugador.sumarPuntos(30);
	}

	@Override
	public void consumirSuperChampinon(SuperChampinon superChampi) {
		jugador.sumarPuntos(50);
	}

	@Override
	public void consumirChampinonVerde(ChampinonVerde champiVerde) {
		jugador.sumarVida();
		jugador.sumarPuntos(100);
	}

	@Override
	public void consumirFlorDeFuego(FlorDeFuego flor) {
		jugador.cambiarEstado(new EstadoFlorDeFuego(jugador));
		jugador.sumarPuntos(30);
	}

	@Override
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
}