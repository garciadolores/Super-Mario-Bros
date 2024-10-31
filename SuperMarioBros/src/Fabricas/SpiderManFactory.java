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
		return new Jugador(new Sprite("/ImagenesEntidades/Spiderman/Estados/Normal/MarioDerecha.png"), x, y, partida);
	}

	@Override
	public BloqueSolido crearBloqueSolido(int x, int y, Partida partida) {
		return new BloqueSolido(new Sprite("/ImagenesEntidades/Spiderman/Bloques/BloqueSolido.png"), x, y, this);
	}

	@Override
	public BloqueDePregunta crearBloqueDePregunta(int x, int y, Partida partida, PowerUp powerUp) {
		return new BloqueDePregunta(new Sprite("/ImagenesEntidades/Mario/Bloques/BloqueDePregunta.png"), x, y, this, powerUp);
	}

	@Override
	public LadrilloSolido crearLadrilloSolido(int x, int y, Partida partida) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public TuberiaCuerpo crearTuberiaCuerpo(int x, int y, Partida partida) {
		// TODO Auto-generated method stub
		return null;
	}

	public TuberiaTope crearTuberiaTope(int x, int y, Partida partida) {
		return null;
	}

	@Override
	public Bandera crearBandera(int x, int y, Partida partida) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ChampinonVerde crearChampinonVerde(int x, int y, Partida partida) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public SuperChampinon crearSuperChampinon(int x, int y, Partida partida) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Estrella crearEstrella(int x, int y, Partida partida) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public FlorDeFuego crearFlorDeFuego(int x, int y, Partida partida) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Moneda crearMoneda(int x, int y, Partida partida) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public PiranhaPlant crearPiranhaPlant(int x, int y, Partida partida) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BuzzyBeetle crearBuzzyBeetle(int x, int y, Partida partida) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Spiny crearSpiny(int x, int y, Partida partida) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Lakitu crearLakitu(int x, int y, Partida partida) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public KoopaTroopa crearKoopaTroopa(int x, int y, Partida partida) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Goomba crearGoomba(int x, int y, Partida partida) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Vacio crearVacio(int x, int y, Partida partida) {
		// TODO Auto-generated method stub
		return null;
	}

}
