package Entidades.EntidadesDinamicas;

import Entidades.EntidadesDinamicas.PowerUps.ChampinonVerde;
import Entidades.EntidadesDinamicas.PowerUps.Estrella;
import Entidades.EntidadesDinamicas.PowerUps.FlorDeFuego;
import Entidades.EntidadesDinamicas.PowerUps.Moneda;
import Entidades.EntidadesDinamicas.PowerUps.SuperChampinon;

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
	public void actualizarSpriteDerecha() {
		jugador.setSpriteDerechaInvencible();
	}
	
	public void actualizarSpriteEstaticoDerecha() {
		jugador.setSpriteInvencible();
	}

	@Override
	public void consumirMoneda(Moneda moneda) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void actualizarSpriteIzquierda() {
		jugador.setSpriteIzquierdaInvencible();
	}

	@Override
	public void actualizarSpriteEstaticoIzquierda() {
		jugador.setSprieInvencibleIzquierdaEstatico();
	}

}
