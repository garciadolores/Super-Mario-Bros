package Entidades.EntidadesDinamicas;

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
	}

	@Override
	public void consumirEstrella(Estrella estrella) {
		jugador.cambiarEstado(new EstadoEstrella(jugador));
		jugador.sumarPuntos(20);
	}

	@Override
	public void consumirSuperChampinon(SuperChampinon superChampi) {
		jugador.cambiarEstado(new EstadoSuperMario(jugador));
		jugador.sumarPuntos(10);
	}

	@Override
	public void consumirChampinonVerde(ChampinonVerde champiVerde) {
		jugador.sumarVida();
		jugador.sumarPuntos(100);
	}

	@Override
	public void consumirFlorDeFuego(FlorDeFuego flor) {
		jugador.cambiarEstado(new EstadoFlorDeFuego(jugador));
		jugador.sumarPuntos(5);
	}
	
	@Override
	public void consumirMoneda(Moneda moneda) {
		jugador.sumarMoneda();
		jugador.sumarPuntos(5);
	}

	@Override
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
}
