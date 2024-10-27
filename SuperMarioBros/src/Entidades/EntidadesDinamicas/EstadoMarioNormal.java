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
		if (jugador.getBoundsRight().intersects(goomba.getBoundsLeft()) ||
			 	jugador.getBoundsLeft().intersects(goomba.getBoundsRight()) ||
				jugador.getBoundsTop().intersects(goomba.getBoundsBottom())){
				//Mario muere
				jugador.morir();
				jugador.resetearPosicion();
				jugador.restarVidas();

		} else if (jugador.getBoundsBottom().intersects(goomba.getBoundsTop())){
			//Goomba muere
			//jugador.getPartida().getPanel().eliminarObserver(goomba.getObserver());
		}
	}


	@Override
	public void recibirDanio(KoopaTroopa koopa) {
		if (jugador.getBoundsRight().intersects(koopa.getBoundsLeft()) ||
			jugador.getBoundsLeft().intersects(koopa.getBoundsRight()) ||
			jugador.getBoundsTop().intersects(koopa.getBoundsBottom())){
			//Mario muere
			jugador.morir();
			jugador.resetearPosicion();
			jugador.restarVidas();

		} else if (jugador.getBoundsBottom().intersects(koopa.getBoundsTop())){
			//koopa muere (aunque habria que hacerle un contador de golpes porque tienen que ser 2 por lo menos)

		}
	}


	@Override
	public void recibirDanio(Lakitu lakitu) {
		if (jugador.getBoundsRight().intersects(lakitu.getBoundsLeft()) ||
		 	jugador.getBoundsLeft().intersects(lakitu.getBoundsRight()) ||
			jugador.getBoundsTop().intersects(lakitu.getBoundsBottom())){
			//Mario muere
			jugador.morir();
			jugador.resetearPosicion();
			jugador.restarVidas();

		} else if (jugador.getBoundsBottom().intersects(lakitu.getBoundsTop())){
			//Lakitu muere

		}
	}


	@Override
	public void recibirDanio(PiranhaPlant plant) {
		if (jugador.getBounds().intersects(plant.getBounds())){
			//Mario muere
			jugador.morir();
			jugador.resetearPosicion();
			jugador.restarVidas();
		}
	}


	@Override
	public void recibirDanio(Spiny spiny) {
		if (jugador.getBounds().intersects(spiny.getBounds())){
				//Mario muere
				jugador.morir();
				jugador.resetearPosicion();
				jugador.restarVidas();
		}
	}


	@Override
	public void recibirDanio(BuzzyBeetle buzzyBeetle) {
		if (jugador.getBoundsRight().intersects(buzzyBeetle.getBoundsLeft()) ||
		 	jugador.getBoundsLeft().intersects(buzzyBeetle.getBoundsRight()) ||
			jugador.getBoundsTop().intersects(buzzyBeetle.getBoundsBottom())){
			//Mario muere
			jugador.morir();
			jugador.resetearPosicion();
			jugador.restarVidas();
			
		} else if (jugador.getBoundsBottom().intersects(buzzyBeetle.getBoundsTop())){
			//Muere el buzzy beetle

		}
	}
}
