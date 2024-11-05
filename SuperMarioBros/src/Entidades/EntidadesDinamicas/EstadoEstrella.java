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
import Entidades.EntidadesEstaticas.Bandera;
import Entidades.EntidadesEstaticas.BloqueDePregunta;
import Entidades.EntidadesEstaticas.BloqueSolido;
import Entidades.EntidadesEstaticas.LadrilloSolido;
import Entidades.EntidadesEstaticas.TuberiaCuerpo;
import Entidades.EntidadesEstaticas.TuberiaTope;
import Entidades.EntidadesEstaticas.Vacio;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Vistas.ObserverEntidades;
import java.util.Timer;
import java.util.TimerTask;

public class EstadoEstrella implements Jugador.EstadosMario {

	private Jugador jugador;
	private Timer timer;
	private AbstractFactory fabrica;
	private boolean jugadorInmune;
	private int contador = 0;

	public EstadoEstrella(Jugador jugador) {
		this.jugador = jugador;
		jugador.setEsInvencible(true);
		jugador.getObserver().actualizar();
		jugador.getPartida().getMusica().pausarMusicaDeFondo();
		jugador.getPartida().getMusica().reproducirSonido("estadoEstrella");
		iniciarTemporizador();
	}
	
	public void setJugadorInmune(boolean valor) {
		jugadorInmune = valor;
	}

	private void iniciarTemporizador() {
		timer = new Timer();
		timer.schedule(new TimerTask() {
			@Override
			public void run() {
				cambiarAEstadoAnterior();
			}

			private void cambiarAEstadoAnterior() {
				jugador.cambiarEstadoActual(jugador.getEstadoAnterior()); // Cambia el estado de Mario a normal
				timer.cancel(); // Cancela el temporizador
				jugador.getObserver().actualizar();
				jugador.getPartida().getMusica().reproducirMusicaDeFondo();
			}
		}, 10000);
	}

	public void consumirEstrella(Estrella estrella) {
		jugador.sumarPuntos(35);
		jugador.getPartida().getMusica().reproducirSonido("agarrarPowerUp");
	}

	public void consumirSuperChampinon(SuperChampinon superChampi) {
		jugador.sumarPuntos(50);
		jugador.getPartida().getMusica().reproducirSonido("agarrarPowerUp");
	}

	public void consumirChampinonVerde(ChampinonVerde champiVerde) {
		jugador.sumarVida();
		jugador.sumarPuntos(100);
		jugador.getPartida().getMusica().reproducirSonido("ganarVida");
	}

	public void consumirFlorDeFuego(FlorDeFuego flor) {
		jugador.sumarPuntos(30);
		jugador.getPartida().getMusica().reproducirSonido("agarrarPowerUp");
	}

	public void consumirMoneda(Moneda moneda) {
		jugador.sumarMoneda();
		jugador.sumarPuntos(5);
		jugador.getPartida().getMusica().reproducirSonido("agarrarMoneda");
	}

	public void setSpriteMoviendoseADerecha() {
		fabrica = jugador.getFabrica();
		if (!jugadorInmune)
			jugador.setSprite(new Sprite(
					"/ImagenesEntidades/" + fabrica.toString() + "/Estados/Estrella/MarioDerechaInvencible.gif"));
	}

	public void setSpriteEstaticoDerecha() {
		fabrica = jugador.getFabrica();
		if (!jugadorInmune)
			jugador.setSprite(
					new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Estados/Estrella/MarioInvencible.gif"));
	}

	public void setSpriteMoviendoseAIzquierda() {
		fabrica = jugador.getFabrica();
		if (!jugadorInmune)
			jugador.setSprite(new Sprite(
					"/ImagenesEntidades/" + fabrica.toString() + "/Estados/Estrella/MarioIzquierdaInvencible.gif"));
	}

	public void setSpriteEstaticoIzquierda() {
		fabrica = jugador.getFabrica();
		if (!jugadorInmune)
			jugador.setSprite(new Sprite("/ImagenesEntidades/" + fabrica.toString()
					+ "/Estados/Estrella/MarioInvencibleIzquierdaEstatico.gif"));
	}

	public void setSpriteSaltando() {
		fabrica = jugador.getFabrica();
		if (!jugadorInmune)
			jugador.setSprite(new Sprite("/ImagenesEntidades/" + fabrica.toString()
					+ "/Estados/Estrella/MarioInvencibleSaltandoDerecha.gif"));
	}

	@Override
	public void setSpriteSaltandoIzquierda() {
		fabrica = jugador.getFabrica();
		if (!jugadorInmune)
			jugador.setSprite(new Sprite("/ImagenesEntidades/" + fabrica.toString()
					+ "/Estados/Estrella/MarioInvencibleSaltandoIzquierda.gif"));
	}
	
	@Override
	public void setSpriteLanzandoBolaDeFuego() {
		
	}

	@Override
	public void recibirDanio(Goomba goomba) {

		if (jugador.getBounds().intersects(goomba.getBounds()) && goomba.estaActivo()) {
			jugador.sumarPuntos(60);
			jugador.getPartida().getPanel().eliminarObserver((ObserverEntidades) goomba.getObserver());
			goomba.setEstaActivo(false);
		}
	}

	@Override
	public void recibirDanio(KoopaTroopa koopa) {
		if (jugador.getBounds().intersects(koopa.getBounds()) && koopa.estaActivo()) {
			jugador.sumarPuntos(90);
			jugador.getPartida().getPanel().eliminarObserver((ObserverEntidades) koopa.getObserver());
			koopa.setEstaActivo(false);
		}
	}

	@Override
	public void recibirDanio(Lakitu lakitu) {
		if (jugador.getBounds().intersects(lakitu.getBounds()) && lakitu.estaActivo()) {
			jugador.sumarPuntos(60);
			jugador.getPartida().getPanel().eliminarObserver((ObserverEntidades) lakitu.getObserver());
			lakitu.setEstaActivo(false);
		}
	}

	@Override
	public void recibirDanio(PiranhaPlant plant) {
		if (jugador.getBounds().intersects(plant.getBounds()) && plant.estaActivo()) {
			jugador.sumarPuntos(30);
			jugador.getPartida().getPanel().eliminarObserver((ObserverEntidades) plant.getObserver());
			plant.setEstaActivo(false);
		}
	}

	@Override
	public void recibirDanio(Spiny spiny) {
		if (jugador.getBounds().intersects(spiny.getBounds()) && spiny.estaActivo()) {
			jugador.sumarPuntos(60);
			jugador.getPartida().getPanel().eliminarObserver((ObserverEntidades) spiny.getObserver());
			spiny.setEstaActivo(false);
		}

	}

	@Override
	public void recibirDanio(BuzzyBeetle buzzyBeetle) {
		if (jugador.getBounds().intersects(buzzyBeetle.getBounds()) && buzzyBeetle.estaActivo()) {
			jugador.sumarPuntos(30);
			jugador.getPartida().getPanel().eliminarObserver((ObserverEntidades) buzzyBeetle.getObserver());
			buzzyBeetle.setEstaActivo(false);
		}
	}

	@Override
	public void golpear(BloqueDePregunta bloqueDePregunta) {
		if (jugador.getBoundsBottom().intersects(bloqueDePregunta.getBounds())) {
			jugador.setVelY(0);
			jugador.setPosY((int) bloqueDePregunta.getPosY() - jugador.getAlto());

			jugador.setEnElAire(false);
		}

		if (jugador.getBoundsTop().intersects(bloqueDePregunta.getBounds())) {
			jugador.setPosY(bloqueDePregunta.getPosY() + jugador.getAlto());
			jugador.setVelY(0);
			bloqueDePregunta.liberarPowerUp();
			contador++;
			if (contador == 1) {
				jugador.getPartida().getMusica().reproducirSonido("aparecePowerUp");
			}
			bloqueDePregunta.getPowerUp().setY((int) (bloqueDePregunta.getPosY() - 32));
			bloqueDePregunta.visitar(jugador);
			bloqueDePregunta.getPowerUp().getObserver().actualizar();

		}

		if (jugador.getBoundsRight().intersects(bloqueDePregunta.getBounds())) {
			jugador.setPosX(bloqueDePregunta.getPosX() - jugador.getAncho());
		}

		if (jugador.getBoundsLeft().intersects(bloqueDePregunta.getBounds())) {
			jugador.setPosX(bloqueDePregunta.getPosX() + jugador.getAncho());
		}
	}

	@Override
	public void golpear(BloqueSolido bloque) {
		if (jugador.getBoundsBottom().intersects(bloque.getBounds())) {
			jugador.setVelY(0);
			jugador.setPosY((int) bloque.getPosY() - jugador.getAlto() + 1);

			jugador.setEnElAire(false);
		}

		if (jugador.getBoundsTop().intersects(bloque.getBounds())) {
			jugador.setPosY(bloque.getPosY() + bloque.getAlto());
			jugador.setVelY(0);
		}

		if (jugador.getBoundsRight().intersects(bloque.getBounds())) {
			jugador.setPosX(bloque.getPosX() - jugador.getAncho());
		}

		if (jugador.getBoundsLeft().intersects(bloque.getBounds())) {
			jugador.setPosX(bloque.getPosX() + jugador.getAncho());
		}
	}

	@Override
	public void golpear(LadrilloSolido ladrillo) {
		if (jugador.getBoundsBottom().intersects(ladrillo.getBounds())) {
			jugador.setVelY(0);
			jugador.setPosY((int) ladrillo.getPosY() - jugador.getAlto() + 1);

			jugador.setEnElAire(false);
		}

		if (jugador.getBoundsTop().intersects(ladrillo.getBounds())) {
			jugador.setPosY(ladrillo.getPosY() + ladrillo.getAlto());
			jugador.setVelY(0);
		}

		if (jugador.getBoundsRight().intersects(ladrillo.getBounds())) {
			jugador.setPosX(ladrillo.getPosX() - jugador.getAncho());
		}

		if (jugador.getBoundsLeft().intersects(ladrillo.getBounds())) {
			jugador.setPosX(ladrillo.getPosX() + jugador.getAncho());
		}
	}

	@Override
	public void golpear(TuberiaCuerpo tuberia) {
		if (jugador.getBoundsBottom().intersects(tuberia.getBounds())) {
			jugador.setVelY(0);
			jugador.setPosY((int) tuberia.getPosY() - jugador.getAlto() + 1);

			jugador.setEnElAire(false);
		}

		if (jugador.getBoundsTop().intersects(tuberia.getBounds())) {
			jugador.setPosY(tuberia.getPosY() + jugador.getAlto());
			jugador.setVelY(0);
		}

		if (jugador.getBoundsRight().intersects(tuberia.getBounds())) {
			jugador.setPosX(tuberia.getPosX() - jugador.getAncho());
		}

		if (jugador.getBoundsLeft().intersects(tuberia.getBounds())) {
			jugador.setPosX(tuberia.getPosX() + jugador.getAncho());
		}
	}

	@Override
	public void golpear(TuberiaTope tuberia) {
		if (jugador.getBoundsBottom().intersects(tuberia.getBounds())) {
			jugador.setVelY(0);
			jugador.setPosY((int) tuberia.getPosY() - jugador.getAlto() + 1);

			jugador.setEnElAire(false);
		}

		if (jugador.getBoundsTop().intersects(tuberia.getBounds())) {
			jugador.setPosY(tuberia.getPosY() + jugador.getAlto());
			jugador.setVelY(0);
		}

		if (jugador.getBoundsRight().intersects(tuberia.getBounds())) {
			jugador.setPosX(tuberia.getPosX() - jugador.getAncho());
		}

		if (jugador.getBoundsLeft().intersects(tuberia.getBounds())) {
			jugador.setPosX(tuberia.getPosX() + jugador.getAncho());
		}
	}

	@Override
	public void golpear(Vacio vacio) {
		if (jugador.getBounds().intersects(vacio.getBounds())) {
			timer.cancel();
			jugador.cambiarEstadoActual(new EstadoMarioNormal(jugador));
			jugador.restarVidas();
			jugador.restarPuntos(15);
		}
	}

	@Override
	public void lanzarBola() {
	}

	@Override
	public void golpear(Bandera bandera) {
		if (jugador.getBounds().intersects(bandera.getBounds())) {
			jugador.getPartida().getJuego().ganarNivel(jugador, jugador.getPartida());
		}

	}

	public void jugadorInmune() {
		jugadorInmune = true;
	}

	public void jugadorVulnerable() {
		jugadorInmune = false;
	}
}