package Entidades.EntidadesDinamicas;

import Entidades.EntidadesDinamicas.PowerUps.ChampinonVerde;
import Entidades.EntidadesDinamicas.PowerUps.Estrella;
import Entidades.EntidadesDinamicas.PowerUps.FlorDeFuego;
import Entidades.EntidadesDinamicas.PowerUps.Moneda;
import Entidades.EntidadesDinamicas.PowerUps.SuperChampinon;
import Fabricas.Sprite;

public class EstadoEstrella implements Jugador.EstadosMario {
	
	private Jugador jugador;
	
	public EstadoEstrella(Jugador jugador) {
		this.jugador = jugador;
	}

	@Override
	public void consumirEstrella(Estrella estrella) {
		jugador.setSpriteInvencible();
	}

	@Override
	public void consumirSuperChampinon(SuperChampinon superChampi) {
		jugador.setSpriteSuperMario();
	}

	@Override
	public void consumirChampinonVerde(ChampinonVerde champiVerde) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void consumirFlorDeFuego(FlorDeFuego flor) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void consumirMoneda(Moneda moneda) {
		// TODO Auto-generated method stub
		
	}

	public void setSpriteMoviendoseADerecha() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/MarioDerechaInvencible.gif"));
	}
	
	public void setSpriteEstaticoDerecha() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/MarioInvencible.gif"));
	}

	public void setSpriteMoviendoseAIzquierda() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/MarioIzquierdaInvencible.gif"));
	}

	public void setSpriteEstaticoIzquierda() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/MarioInvencibleIzquierdaEstatico.gif"));
	}



}
