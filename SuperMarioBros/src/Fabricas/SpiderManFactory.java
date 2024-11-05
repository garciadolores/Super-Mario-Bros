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
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Spiderman/Estados/Normal/MarioDerecha.png");
		return new Jugador(rutaSprite, x, y, partida, new SpiderManFactory());
	}

	@Override
	public BloqueSolido crearBloqueSolido(int x, int y, Partida partida) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Mario/Bloques/BloqueSolido.png");
		return new BloqueSolido(rutaSprite, x, y, this);
	}

	@Override
	public BloqueDePregunta crearBloqueDePregunta(int x, int y, Partida partida, PowerUp powerUp) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Mario/Bloques/BloqueDePregunta.png");
		return new BloqueDePregunta(rutaSprite, x, y, this, powerUp);
	}

	@Override
	public LadrilloSolido crearLadrilloSolido(int x, int y, Partida partida) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Mario/Bloques/Ladrillo.png");
		return new LadrilloSolido(rutaSprite, x, y, this);
	}

	@Override
	public TuberiaCuerpo crearTuberiaCuerpo(int x, int y, Partida partida) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Mario/Bloques/TuberiaCuerpo.png");
		return new TuberiaCuerpo(rutaSprite, x, y, this);
	}

	public TuberiaTope crearTuberiaTope(int x, int y, Partida partida) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Mario/Bloques/TuberiaTope.png");
		return new TuberiaTope(rutaSprite, x, y, this);
	}

	@Override
	public Bandera crearBandera(int x, int y, Partida partida) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Mario/Bloques/Bandera.png");
		return new Bandera(rutaSprite, x, y, this);
	}

	@Override
	public Vacio crearVacio(int x, int y, Partida partida) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Mario/Bloques/Vacio.png");
		return new Vacio(rutaSprite, x, y, this);
	}

	@Override
	public ChampinonVerde crearChampinonVerde(int x, int y, Partida partida) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Spiderman/PowerUps/ChampinonVerde.png");
		return new ChampinonVerde(rutaSprite, x, y, this);
	}

	@Override
	public SuperChampinon crearSuperChampinon(int x, int y, Partida partida) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Spiderman/PowerUps/SuperChampinon.gif");
		return new SuperChampinon(rutaSprite, x, y, this);
	}

	@Override
	public Estrella crearEstrella(int x, int y, Partida partida) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Spiderman/PowerUps/estrella.gif");
		return new Estrella(rutaSprite, x, y, this);
	}

	@Override
	public FlorDeFuego crearFlorDeFuego(int x, int y, Partida partida) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Spiderman/PowerUps/florDeFuego.png");
		return new FlorDeFuego(rutaSprite, x, y, this);
	}

	@Override
	public Moneda crearMoneda(int x, int y, Partida partida) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Spiderman/PowerUps/Moneda.png");
		return new Moneda(rutaSprite, x, y, this);
	}

	@Override
	public PiranhaPlant crearPiranhaPlant(int x, int y, Partida partida) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Spiderman/Enemigos/PiranhaPlant.png");
		return new PiranhaPlant(rutaSprite, x, y, partida, this);
	}

	@Override
	public BuzzyBeetle crearBuzzyBeetle(int x, int y, Partida partida) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Spiderman/Enemigos/BuzzyBeetleDerecha.gif");
		return new BuzzyBeetle(rutaSprite, x, y, partida, this);
	}

	@Override
	public Spiny crearSpiny(int x, int y, Partida partida) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Spiderman/Enemigos/SpinyDerecha.gif");
		return new Spiny(rutaSprite, x, y, partida, this);
	}

	@Override
	public Lakitu crearLakitu(int x, int y, Partida partida) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Spiderman/Enemigos/Lakitu.gif");
		return new Lakitu(rutaSprite, x, y, partida, this);
	}

	@Override
	public KoopaTroopa crearKoopaTroopa(int x, int y, Partida partida) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Spiderman/Enemigos/KoopaTroopa.png");
		return new KoopaTroopa(rutaSprite, x, y, partida, this);
	}

	@Override
	public Goomba crearGoomba(int x, int y, Partida partida) {
		Sprite rutaSprite = new Sprite("/ImagenesEntidades/Spiderman/Enemigos/GoombaDerecha.gif");
		return new Goomba(rutaSprite, x, y, partida, this);
	}

	public String toString() {
		return "Spiderman";
	}
}