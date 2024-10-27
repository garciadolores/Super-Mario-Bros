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

public class EstadoFlorDeFuego implements Jugador.EstadosMario{
	
	private Jugador jugador;
	
	public EstadoFlorDeFuego(Jugador jugador) {
		this.jugador = jugador;
	}

	@Override
	public void consumirEstrella(Estrella estrella) {
		jugador.cambiarEstadoActual(new EstadoEstrella(jugador));
	}

	@Override
	public void consumirSuperChampinon(SuperChampinon superChampi) {
		jugador.sumarPuntos(50);
	}

	@Override
	public void consumirChampinonVerde(ChampinonVerde champiVerde) {
		jugador.sumarPuntos(100);
	}

	@Override
	public void consumirFlorDeFuego(FlorDeFuego flor) {
		jugador.sumarPuntos(50);
	}

	@Override
	public void consumirMoneda(Moneda moneda) {
		jugador.sumarPuntos(5);
	}

	@Override
	public void setSpriteMoviendoseADerecha() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/FlorDeFuego/marioFlorDeFuegoDerecha.gif"));
	}

	@Override
	public void setSpriteMoviendoseAIzquierda() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/FlorDeFuego/marioFlorDeFuegoIzquierda.gif"));
	}

	@Override
	public void setSpriteEstaticoDerecha() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/FlorDeFuego/marioFlorDeFuegoDerecha.png"));
	}

	@Override
	public void setSpriteEstaticoIzquierda() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/FlorDeFuego/marioFlorDeFuegoIzquierda.png"));
	}

	@Override
	public void setSpriteSaltando() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/FlorDeFuego/marioFlorDeFuegoSaltando.png"));
	}

	@Override
	public void setSpriteSaltandoIzquierda() {
		jugador.setSprite(new Sprite("/ImagenesEntidades/Mario/Estados/FlorDeFuego/marioFlorDeFuegoSaltandoIzquierda.png"));
	}

	@Override
	public void recibirDanio(Goomba goomba) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void recibirDanio(KoopaTroopa koopa) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void recibirDanio(Lakitu lakitu) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void recibirDanio(PiranhaPlant plant) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void recibirDanio(Spiny spiny) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void recibirDanio(BuzzyBeetle buzzyBeetle) {
		// TODO Auto-generated method stub
		
	}

}
