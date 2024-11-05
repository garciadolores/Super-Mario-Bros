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

public class EstadoFlorDeFuego implements Jugador.EstadosMario {

	private Jugador jugador;
	private AbstractFactory fabrica;
	private boolean jugadorInmune;
	private Timer timerInvencible;
	private TimerTask tareaInvencible;
	private int contador = 0;

	public EstadoFlorDeFuego(Jugador jugador) {
		this.jugador = jugador;
		jugador.cambiarAlto(59);
		jugador.cambiarAncho(36);
		jugador.getObserver().actualizar();
	}
	
	public void setJugadorInmune(boolean valor) {
		jugadorInmune = valor;
	}
	
	private void inicializarTareaInvencible() {
        if (tareaInvencible != null) {
            tareaInvencible.cancel(); // Cancelar la tarea anterior si aún está activa
        }
        tareaInvencible = new TimerTask() {
            @Override
            public void run() {
                jugador.setEsInvencible(false);
            }
        };
    }

    // Método que usa el Timer y TimerTask
    private void activarInvencibilidad() {
        jugador.setEsInvencible(true);
        inicializarTareaInvencible(); // Inicializar o reiniciar la tarea
        if (timerInvencible != null) {
            timerInvencible.cancel(); // Cancelar el Timer anterior si existe
        }
        timerInvencible = new Timer();
        timerInvencible.schedule(tareaInvencible, 2000); // Programar la tarea
    }

	@Override
	public void consumirEstrella(Estrella estrella) {
		jugador.cambiarEstadoActual(new EstadoSuperMarioInvencible(jugador));
		jugador.getPartida().getMusica().reproducirSonido("agarrarPowerUp");
	}

	@Override
	public void consumirSuperChampinon(SuperChampinon superChampi) {
		jugador.sumarPuntos(50);
		jugador.getPartida().getMusica().reproducirSonido("agarrarPowerUp");
	}

	@Override
	public void consumirChampinonVerde(ChampinonVerde champiVerde) {
		jugador.sumarPuntos(100);
		jugador.sumarVida();
		jugador.getPartida().getMusica().reproducirSonido("agarrarPowerUp");
	}

	@Override
	public void consumirFlorDeFuego(FlorDeFuego flor) {
		jugador.sumarPuntos(50);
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
			jugador.setSprite(new Sprite(
					"/ImagenesEntidades/" + fabrica.toString() + "/Estados/FlorDeFuego/marioFlorDeFuegoDerecha.gif"));
	}

	@Override
	public void setSpriteMoviendoseAIzquierda() {
		fabrica = jugador.getFabrica();
		if (!jugadorInmune)
			jugador.setSprite(new Sprite(
					"/ImagenesEntidades/" + fabrica.toString() + "/Estados/FlorDeFuego/marioFlorDeFuegoIzquierda.gif"));
	}

	@Override
	public void setSpriteEstaticoDerecha() {
		fabrica = jugador.getFabrica();
		if (!jugadorInmune)
			jugador.setSprite(new Sprite(
					"/ImagenesEntidades/" + fabrica.toString() + "/Estados/FlorDeFuego/marioFlorDeFuegoDerecha.png"));
	}

	@Override
	public void setSpriteEstaticoIzquierda() {
		fabrica = jugador.getFabrica();
		if (!jugadorInmune)
			jugador.setSprite(new Sprite(
					"/ImagenesEntidades/" + fabrica.toString() + "/Estados/FlorDeFuego/marioFlorDeFuegoIzquierda.png"));
	}

	@Override
	public void setSpriteSaltando() {
		fabrica = jugador.getFabrica();
		if (!jugadorInmune)
			jugador.setSprite(new Sprite(
					"/ImagenesEntidades/" + fabrica.toString() + "/Estados/FlorDeFuego/marioFlorDeFuegoSaltando.png"));
	}

	@Override
	public void setSpriteSaltandoIzquierda() {
		fabrica = jugador.getFabrica();
		if (!jugadorInmune)
			jugador.setSprite(new Sprite("/ImagenesEntidades/" + fabrica.toString()+ "/Estados/FlorDeFuego/marioFlorDeFuegoSaltandoIzquierda.png"));
	}
	
	@Override
	public void setSpriteLanzandoBolaDeFuego() {
		if (!jugadorInmune)
			jugador.setSprite(new Sprite("/ImagenesEntidades/" + fabrica.toString()+ "/Estados/FlorDeFuego/marioFlorDeFuegoBolaDeFuego.png"));
	}

	@Override
	public void golpear(BloqueDePregunta bloqueDePregunta) {
		if (jugador.getBoundsBottom().intersects(bloqueDePregunta.getBounds())) {
			jugador.setVelY(0);
			jugador.setPosY((int) bloqueDePregunta.getPosY() - jugador.getAlto() - 1);
			jugador.setEnElAire(false);
		}

		if (jugador.getBoundsTop().intersects(bloqueDePregunta.getBounds())) {
			jugador.setPosY(bloqueDePregunta.getPosY() + jugador.getAlto() );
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
			jugador.setPosY((int) bloque.getPosY() - jugador.getAlto());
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
			jugador.setPosY((int) ladrillo.getPosY() - jugador.getAlto());
			jugador.setEnElAire(false);
		}

		if (jugador.getBoundsTop().intersects(ladrillo.getBounds())) {
			jugador.setPosY(ladrillo.getPosY() + ladrillo.getAlto());
			jugador.setVelY(0);
			ladrillo.destruir();
			jugador.getPartida().bloqueAEliminar(ladrillo);
			jugador.getPartida().getMusica().reproducirSonido("romperBloque");
		}

		if (jugador.getBoundsRight().intersects(ladrillo.getBounds())) {
			jugador.setPosX(ladrillo.getPosX() - jugador.getAncho());
			//jugador.setVelX(0);
		}

		if (jugador.getBoundsLeft().intersects(ladrillo.getBounds())) {
			jugador.setPosX(ladrillo.getPosX() + jugador.getAncho());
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
			jugador.setPosX(tuberia.getPosX() - jugador.getAncho());
			//jugador.setVelX(0);
		}

		if (jugador.getBoundsLeft().intersects(tuberia.getBounds())) {
			jugador.setPosX(tuberia.getPosX() + jugador.getAncho());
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
			jugador.setPosX(tuberia.getPosX() - jugador.getAncho());
			//jugador.setVelX(0);
		}

		if (jugador.getBoundsLeft().intersects(tuberia.getBounds())) {
			jugador.setPosX(tuberia.getPosX() + jugador.getAncho());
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
	public void recibirDanio(Goomba goomba) {
		if (!jugador.getEnElAire()) {
			if (jugador.getBounds().intersects(goomba.getBounds()) && !jugador.esInvencible() && !jugadorInmune) {
				jugador.cambiarEstadoActual(new EstadoMarioNormal(jugador));
				jugador.cambiarAlto(32);
				jugador.cambiarAncho(32);
				activarInvencibilidad();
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
			} else if (koopa.getGolpes() == 2) {
				jugador.getPartida().getPanel().eliminarObserver((ObserverEntidades) koopa.getObserver());
				jugador.getPartida().enemigoAEliminar(koopa);
				jugador.setVelY(-5);
				jugador.sumarPuntos(90);
				jugador.getPartida().getMusica().reproducirSonido("matarEnemigo");
			}
		} else if ((jugador.getBoundsTop().intersects(koopa.getBoundsBottom()) && !jugador.esInvencible() && koopa.estaActivo() && !jugadorInmune) || (!jugador.getEnElAire() && !jugador.esInvencible() && koopa.estaActivo() && !jugadorInmune)){
			jugador.cambiarEstadoActual(new EstadoMarioNormal(jugador));
			jugador.cambiarAlto(32);
			jugador.cambiarAncho(32);
			activarInvencibilidad();
		} else if ((jugador.getBoundsRight().intersects(koopa.getBoundsLeft()) && !jugador.esInvencible() && koopa.estaActivo() && !jugadorInmune) || (!jugador.getEnElAire() && !jugador.esInvencible() && koopa.estaActivo() && !jugadorInmune)){
			jugador.cambiarEstadoActual(new EstadoMarioNormal(jugador));
			jugador.cambiarAlto(32);
			jugador.cambiarAncho(32);
			activarInvencibilidad();
		} else if ((jugador.getBoundsLeft().intersects(koopa.getBoundsRight()) && !jugador.esInvencible() && koopa.estaActivo() && !jugadorInmune) || (!jugador.getEnElAire() && !jugador.esInvencible() && koopa.estaActivo() && !jugadorInmune)){
			jugador.cambiarEstadoActual(new EstadoMarioNormal(jugador));
			jugador.cambiarAlto(32);
			jugador.cambiarAncho(32);
			activarInvencibilidad();
		}
	}

	@Override
	public void recibirDanio(Lakitu lakitu) {
		if (!jugador.getEnElAire()) {
			if (jugador.getBounds().intersects(lakitu.getBounds()) && !jugador.esInvencible() && !jugadorInmune) {
				jugador.cambiarEstadoActual(new EstadoMarioNormal(jugador));
				jugador.cambiarAlto(32);
				jugador.cambiarAncho(32);
				activarInvencibilidad();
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
		jugador.cambiarEstadoActual(new EstadoMarioNormal(jugador));
		jugador.cambiarAlto(32);
		jugador.cambiarAncho(32);
		activarInvencibilidad();
	}

	@Override
	public void recibirDanio(Spiny spiny) {
		jugador.cambiarEstadoActual(new EstadoMarioNormal(jugador));
		jugador.cambiarAlto(32);
		jugador.cambiarAncho(32);
		activarInvencibilidad();
	}

	@Override
	public void recibirDanio(BuzzyBeetle buzzyBeetle) {
		if (!jugador.getEnElAire()) {
			if (jugador.getBounds().intersects(buzzyBeetle.getBounds()) && !jugador.esInvencible() && !jugadorInmune) {
				jugador.cambiarEstadoActual(new EstadoMarioNormal(jugador));
				jugador.cambiarAlto(32);
				jugador.cambiarAncho(32);
				activarInvencibilidad();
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
		if (jugador.getPartida().cantBolasActivas() < 3) {

			boolean direccionJugador = jugador.getMiraDerecha();

			BolaDeFuego bola = new BolaDeFuego(new Sprite("/ImagenesEntidades/"+fabrica.toString()+"/BolaDeFuego.gif"), jugador.getX(),
					(int) jugador.getY(), direccionJugador, jugador.getPartida());
			jugador.getPartida().getMusica().reproducirSonido("lanzandoBolaDeFuego");
			if (jugador.getMiraDerecha()) {
				bola.setX(jugador.getPosX() + jugador.getAncho());
				bola.setY(jugador.getPosY() + (jugador.getAlto() / 2));
			} else {
				bola.setX(jugador.getPosX());
				bola.setY(jugador.getPosY() + (jugador.getAlto() / 2));
			}
			jugador.getPartida().agregarBola(bola);
		}
	}

}