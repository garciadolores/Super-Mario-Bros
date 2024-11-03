package Fabricas;

import Entidades.EntidadesDinamicas.Jugador;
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
import Entidades.EntidadesDinamicas.PowerUps.PowerUp;
import Entidades.EntidadesDinamicas.PowerUps.SuperChampinon;
import Entidades.EntidadesEstaticas.Bandera;
import Entidades.EntidadesEstaticas.BloqueDePregunta;
import Entidades.EntidadesEstaticas.BloqueSolido;
import Entidades.EntidadesEstaticas.LadrilloSolido;
import Entidades.EntidadesEstaticas.TuberiaCuerpo;
import Entidades.EntidadesEstaticas.TuberiaTope;
import Entidades.EntidadesEstaticas.Vacio;
import Juego.Partida;

public class SpiderManFactory implements AbstractFactory {

	@Override
	public Jugador crearJugador(int x, int y, Partida partida) {
		return new Jugador(new Sprite("/ImagenesEntidades/Spiderman/Estados/Normal/MarioDerecha.png"), x, y, partida, new SpiderManFactory());
	}

	@Override
	public BloqueSolido crearBloqueSolido(int x, int y, Partida partida) {
		return new BloqueSolido(new Sprite("/ImagenesEntidades/Mario/Bloques/BloqueSolido.png"), x, y, this);
	}

	@Override
	public BloqueDePregunta crearBloqueDePregunta(int x, int y, Partida partida, PowerUp powerUp) {
		return new BloqueDePregunta(new Sprite("/ImagenesEntidades/Mario/Bloques/BloqueDePregunta.png"), x, y, this, powerUp);
	}

	@Override
	public LadrilloSolido crearLadrilloSolido(int x, int y, Partida partida) {
		return new LadrilloSolido(new Sprite("/ImagenesEntidades/Mario/Bloques/Ladrillo.png"), x, y, this);
	}

	@Override
	public TuberiaCuerpo crearTuberiaCuerpo(int x, int y, Partida partida) {
		return new TuberiaCuerpo(new Sprite("/ImagenesEntidades/Mario/Bloques/TuberiaCuerpo.png"), x, y, this);
	}

	public TuberiaTope crearTuberiaTope(int x, int y, Partida partida) {
		return new TuberiaTope(new Sprite("/ImagenesEntidades/Mario/Bloques/TuberiaTope.png"), x, y, this);
	}

	@Override
	public Bandera crearBandera(int x, int y, Partida partida) {
		return new Bandera(new Sprite("/ImagenesEntidades/Mario/Bloques/Bandera.png"), x, y, this);
	}

	@Override
	public Vacio crearVacio(int x, int y, Partida partida) {
		return new Vacio(new Sprite("/ImagenesEntidades/Mario/Bloques/Vacio.png"), x, y, this);
	}

	@Override
	public ChampinonVerde crearChampinonVerde(int x, int y, Partida partida) {
		return new ChampinonVerde(new Sprite("/ImagenesEntidades/Spiderman/PowerUps/ChampinonVerde.png"), x, y, this);
	}

	@Override
	public SuperChampinon crearSuperChampinon(int x, int y, Partida partida) {
		return new SuperChampinon(new Sprite("/ImagenesEntidades/Spiderman/PowerUps/SuperChampinon.gif"), x, y, this);
	}

	@Override
	public Estrella crearEstrella(int x, int y, Partida partida) {
		return new Estrella(new Sprite("/ImagenesEntidades/Spiderman/PowerUps/estrella.gif"), x, y, this);
	}

	@Override
	public FlorDeFuego crearFlorDeFuego(int x, int y, Partida partida) {
		return new FlorDeFuego(new Sprite("/ImagenesEntidades/Spiderman/PowerUps/florDeFuego.png"), x, y, this);
	}

	@Override
	public Moneda crearMoneda(int x, int y, Partida partida) {
		return new Moneda(new Sprite("/ImagenesEntidades/Spiderman/PowerUps/Moneda.png"), x, y, this);
	}

	@Override
	public PiranhaPlant crearPiranhaPlant(int x, int y, Partida partida) {
		return new PiranhaPlant(new Sprite("/ImagenesEntidades/Spiderman/Enemigos/PiranhaPlant.png"), x, y, partida, this);
	}

	@Override
	public BuzzyBeetle crearBuzzyBeetle(int x, int y, Partida partida) {
		return new BuzzyBeetle(new Sprite("/ImagenesEntidades/Spiderman/Enemigos/BuzzyBeetle.gif"), x, y, partida, this);
	}

	@Override
	public Spiny crearSpiny(int x, int y, Partida partida) {
		return new Spiny(new Sprite("/ImagenesEntidades/Spiderman/Enemigos/Spiny.gif"), x, y, partida, this);
	}

	@Override
	public Lakitu crearLakitu(int x, int y, Partida partida) {
		return new Lakitu(new Sprite("/ImagenesEntidades/Spiderman/Enemigos/Lakitu.gif"), x, y, partida, this);
	}

	@Override
	public KoopaTroopa crearKoopaTroopa(int x, int y, Partida partida) {
		return new KoopaTroopa(new Sprite("/ImagenesEntidades/Spiderman/Enemigos/KoopaTroopa.png"), x, y, partida, this);
	}

	@Override
	public Goomba crearGoomba(int x, int y, Partida partida) {
		return new Goomba(new Sprite("/ImagenesEntidades/Spiderman/Enemigos/Goomba.gif"), x, y, partida, this);
	}

	public String toString() {
		return "Spiderman";
	}
}