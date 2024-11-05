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

public class EstadoMarioNormal implements Jugador.EstadosMario {

	private Jugador jugador;
	private AbstractFactory fabrica;
	private boolean jugadorInmune;
	private int contador = 0;

	public EstadoMarioNormal(Jugador jugador) {
		this.jugador = jugador;
		jugador.cambiarAlto(32);
		jugador.cambiarAncho(32);
	}

	@Override
	public void consumirEstrella(Estrella estrella) {
		jugador.cambiarEstadoActual(new EstadoEstrella(jugador));
		jugador.sumarPuntos(20);
		jugador.getPartida().getMusica().reproducirSonido("agarrarPowerUp");
	}

	@Override
	public void consumirSuperChampinon(SuperChampinon superChampi) {
		jugador.cambiarEstadoActual(new EstadoSuperMario(jugador));
		jugador.sumarPuntos(10);
		jugador.getPartida().getMusica().reproducirSonido("agarrarPowerUp");
	}

	@Override
	public void consumirChampinonVerde(ChampinonVerde champiVerde) {
		jugador.sumarVida();
		jugador.sumarPuntos(100);
		jugador.getPartida().getMusica().reproducirSonido("ganarVida");
	}

	@Override
	public void consumirFlorDeFuego(FlorDeFuego flor) {
		jugador.cambiarEstadoActual(new EstadoFlorDeFuego(jugador));
		jugador.sumarPuntos(5);
		jugador.getPartida().getMusica().reproducirSonido("agarrarPowerUp");
	}

	@Override
	public void consumirMoneda(Moneda moneda) {
		jugador.sumarMoneda();
		jugador.sumarPuntos(5);
		jugador.getPartida().getMusica().reproducirSonido("agarrarMoneda");
	}

	@Override
	public void setSpriteMoviendoseADerecha() {
		fabrica = jugador.getFabrica();
		if (!jugadorInmune)
			jugador.setSprite(new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Estados/Normal/derecha.gif"));
	}

	@Override
	public void setSpriteMoviendoseAIzquierda() {
		fabrica = jugador.getFabrica();
		if (!jugadorInmune)
			jugador.setSprite(new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Estados/Normal/izquierda.gif"));
	}

	@Override
	public void setSpriteEstaticoDerecha() {
		fabrica = jugador.getFabrica();
		if (!jugadorInmune)
			jugador.setSprite(
					new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Estados/Normal/MarioDerecha.png"));
	}

	@Override
	public void setSpriteEstaticoIzquierda() {
		fabrica = jugador.getFabrica();
		if (!jugadorInmune)
			jugador.setSprite(
					new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Estados/Normal/MarioIzquierda.png"));
	}

	@Override
	public void setSpriteSaltando() {
		fabrica = jugador.getFabrica();
		if (!jugadorInmune)
			jugador.setSprite(
					new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Estados/Normal/MarioSaltando.png"));
	}

	@Override
	public void setSpriteSaltandoIzquierda() {
		fabrica = jugador.getFabrica();
		if (!jugadorInmune)
			jugador.setSprite(new Sprite(
					"/ImagenesEntidades/" + fabrica.toString() + "/Estados/Normal/MarioSaltandoIzquierda.png"));
	}
	
	@Override
	public void setSpriteLanzandoBolaDeFuego() {
		
	}

	@Override
	public void recibirDanio(Goomba goomba) {
		if (!jugador.getEnElAire()) {
			if (jugador.getBounds().intersects(goomba.getBounds()) && !jugador.esInvencible() && goomba.estaActivo() && !jugadorInmune) {
				jugador.restarPuntos(30);
				jugador.morir();
				jugador.restarVidas();
				goomba.setEstaActivo(false);
			}
		}
		if (jugador.getBounds().intersects(goomba.getBounds()) && jugador.getEnElAire()) {
			jugador.getPartida().getPanel().eliminarObserver((ObserverEntidades) goomba.getObserver());
			jugador.getPartida().enemigoAEliminar(goomba);
			jugador.setVelY(-5);
			jugador.sumarPuntos(60);
			jugador.getPartida().getMusica().reproducirSonido("matarEnemigo");
		}
	}

	@Override
	public void recibirDanio(KoopaTroopa koopa) {
		if (jugador.getBoundsBottom().intersects(koopa.getBoundsTop())){
			if (koopa.getGolpes() == 1) {
				koopa.agregarGolpes();
				jugador.setVelY(-5);
				jugador.setPosY(koopa.getPosY()-jugador.getAlto());
			} else if (koopa.getGolpes() == 2) {
				jugador.getPartida().getPanel().eliminarObserver((ObserverEntidades) koopa.getObserver());
				jugador.getPartida().enemigoAEliminar(koopa);
				jugador.setVelY(-5);
				jugador.sumarPuntos(90);
				jugador.getPartida().getMusica().reproducirSonido("matarEnemigo");
			}
		} else if ((jugador.getBoundsTop().intersects(koopa.getBoundsBottom()) && !jugador.esInvencible() && koopa.estaActivo() && !jugadorInmune) || (!jugador.getEnElAire() && !jugador.esInvencible() && koopa.estaActivo() && !jugadorInmune)){
			jugador.restarPuntos(45);
			jugador.morir();
			jugador.restarVidas();
			koopa.setEstaActivo(false);
		} else if ((jugador.getBoundsRight().intersects(koopa.getBoundsLeft()) && !jugador.esInvencible() && koopa.estaActivo() && !jugadorInmune) || (!jugador.getEnElAire() && !jugador.esInvencible() && koopa.estaActivo() && !jugadorInmune)){
			jugador.restarPuntos(45);
			jugador.morir();
			jugador.restarVidas();
			koopa.setEstaActivo(false);
		} else if ((jugador.getBoundsLeft().intersects(koopa.getBoundsRight()) && !jugador.esInvencible() && koopa.estaActivo() && !jugadorInmune) || (!jugador.getEnElAire() && !jugador.esInvencible() && koopa.estaActivo() && !jugadorInmune)){
			jugador.restarPuntos(45);
				jugador.morir();
				jugador.restarVidas();
				koopa.setEstaActivo(false);
		}
	}

	@Override
	public void recibirDanio(Lakitu lakitu) {
		if (!jugador.getEnElAire()) {
			if (jugador.getBounds().intersects(lakitu.getBounds()) && !jugador.esInvencible() && lakitu.estaActivo() && !jugadorInmune) {
				jugador.morir();
				jugador.restarVidas();
				lakitu.setEstaActivo(false);
			}
		}
		if (jugador.getBounds().intersects(lakitu.getBounds()) && jugador.getEnElAire()) {
			jugador.getPartida().getPanel().eliminarObserver((ObserverEntidades) lakitu.getObserver());
			jugador.getPartida().enemigoAEliminar(lakitu);
			jugador.setVelY(-5);
			jugador.sumarPuntos(60);
			jugador.getPartida().getMusica().reproducirSonido("matarEnemigo");
		}
	}

	@Override
	public void recibirDanio(PiranhaPlant plant) {
		if (jugador.getBounds().intersects(plant.getBounds()) && !jugador.esInvencible() && plant.estaActivo() && !jugadorInmune) {
			jugador.restarPuntos(30);
			jugador.morir();
			jugador.restarVidas();
			plant.setEstaActivo(false);
		}
	}

	@Override
	public void recibirDanio(Spiny spiny) {
		if (jugador.getBounds().intersects(spiny.getBounds()) && !jugador.esInvencible() && spiny.estaActivo() && !jugadorInmune) {
			jugador.restarPuntos(30);
			jugador.morir();
			jugador.restarVidas();
			spiny.setEstaActivo(false);
		}
	}

	@Override
	public void recibirDanio(BuzzyBeetle buzzyBeetle) {
		if (!jugador.getEnElAire()) {
			if (jugador.getBounds().intersects(buzzyBeetle.getBounds()) && !jugador.esInvencible() && buzzyBeetle.estaActivo() && !jugadorInmune) {
				jugador.restarPuntos(15);
				jugador.morir();
				jugador.restarVidas();
				buzzyBeetle.setEstaActivo(false);
			}
		}
		if (jugador.getBounds().intersects(buzzyBeetle.getBounds()) && jugador.getEnElAire()) {
			jugador.getPartida().getPanel().eliminarObserver((ObserverEntidades) buzzyBeetle.getObserver());
			jugador.getPartida().enemigoAEliminar(buzzyBeetle);
			jugador.setVelY(-5);
			jugador.sumarPuntos(30);
			jugador.getPartida().getMusica().reproducirSonido("matarEnemigo");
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
			contador++;
			if (contador == 1 && bloqueDePregunta.tienePowerUp()) {
				bloqueDePregunta.liberarPowerUp();
				jugador.getPartida().getMusica().reproducirSonido("aparecePowerUp");
				
			}
			bloqueDePregunta.getPowerUp().setY((int) (bloqueDePregunta.getPosY() - 32));
			bloqueDePregunta.visitar(jugador);
			bloqueDePregunta.getPowerUp().getObserver().actualizar();

		}

		if (jugador.getBoundsRight().intersects(bloqueDePregunta.getBounds())) {
			jugador.setPosX(bloqueDePregunta.getPosX() - jugador.getAlto());
			//jugador.setVelX(0);
		}

		if (jugador.getBoundsLeft().intersects(bloqueDePregunta.getBounds())) {
			jugador.setPosX(bloqueDePregunta.getPosX() + jugador.getAlto());
			//jugador.setVelX(0);
		}
		contador = 0;
	}

	@Override
	public void golpear(BloqueSolido bloque) {
		if (jugador.getBoundsBottom().intersects(bloque.getBounds())) {
			jugador.setVelY(0);
			jugador.setPosY(bloque.getPosY() - jugador.getAlto());

			jugador.setEnElAire(false);
		}

		if (jugador.getBoundsTop().intersects(bloque.getBounds())) {
			jugador.setPosY(bloque.getPosY() + jugador.getAlto());
			jugador.setVelY(0);
		}

		if (jugador.getBoundsRight().intersects(bloque.getBounds())) {
			jugador.setPosX(bloque.getPosX() - jugador.getAlto());
			//jugador.setVelX(0);
		}

		if (jugador.getBoundsLeft().intersects(bloque.getBounds())) {
			jugador.setPosX(bloque.getPosX() + jugador.getAlto());
			//jugador.setVelX(0);
		}
	}

	@Override
	public void golpear(LadrilloSolido ladrillo) {
		if (jugador.getBoundsBottom().intersects(ladrillo.getBounds())) {
			jugador.setVelY(0);
			jugador.setPosY(ladrillo.getPosY() - jugador.getAlto());

			jugador.setEnElAire(false);
		}

		if (jugador.getBoundsTop().intersects(ladrillo.getBounds())) {
			jugador.setPosY(ladrillo.getPosY() + jugador.getAlto());
			jugador.setVelY(0);
		}

		if (jugador.getBoundsRight().intersects(ladrillo.getBounds())) {
			jugador.setPosX(ladrillo.getPosX() - jugador.getAlto());
			//jugador.setVelX(0);
		}

		if (jugador.getBoundsLeft().intersects(ladrillo.getBounds())) {
			jugador.setPosX(ladrillo.getPosX() + jugador.getAlto());
			//jugador.setVelX(0);
		}
	}

	@Override
	public void golpear(TuberiaCuerpo tuberia) {
		if (jugador.getBoundsBottom().intersects(tuberia.getBounds())) {
			jugador.setVelY(0);
			jugador.setPosY((int) tuberia.getPosY() - jugador.getAlto());

			jugador.setEnElAire(false);
		}

		if (jugador.getBoundsTop().intersects(tuberia.getBounds())) {
			jugador.setPosY(tuberia.getPosY() + jugador.getAlto());
			jugador.setVelY(0);
		}

		if (jugador.getBoundsRight().intersects(tuberia.getBounds())) {
			jugador.setPosX(tuberia.getPosX() - jugador.getAlto());
			//jugador.setVelX(0);
		}

		if (jugador.getBoundsLeft().intersects(tuberia.getBounds())) {
			jugador.setPosX(tuberia.getPosX() + jugador.getAlto());
			//jugador.setVelX(0);
		}
	}

	@Override
	public void golpear(TuberiaTope tuberia) {
		if (jugador.getBoundsBottom().intersects(tuberia.getBounds())) {
			jugador.setVelY(0);
			jugador.setPosY((int) tuberia.getPosY() - jugador.getAlto());

			jugador.setEnElAire(false);
		}

		if (jugador.getBoundsTop().intersects(tuberia.getBounds())) {
			jugador.setPosY(tuberia.getPosY() + jugador.getAlto());
			jugador.setVelY(0);
		}

		if (jugador.getBoundsRight().intersects(tuberia.getBounds())) {
			jugador.setPosX(tuberia.getPosX() - jugador.getAlto());
			//jugador.setVelX(0);
		}

		if (jugador.getBoundsLeft().intersects(tuberia.getBounds())) {
			jugador.setPosX(tuberia.getPosX() + jugador.getAlto());
			//jugador.setVelX(0);
		}
	}

	@Override
	public void golpear(Vacio vacio) {
		if (jugador.getBounds().intersects(vacio.getBounds())) {
			jugador.cambiarEstadoActual(new EstadoMarioNormal(jugador));
			jugador.restarVidas();
			jugador.restarPuntos(15);
			jugador.morir();
		}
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

	@Override
	public void lanzarBola() {
	}

	@Override
	public void setJugadorInmune(boolean valor) {
		// TODO Auto-generated method stub
		
	}
}