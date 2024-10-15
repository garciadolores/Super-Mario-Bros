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
import Entidades.EntidadesDinamicas.PowerUps.SuperChampinon;
import Entidades.EntidadesEstaticas.Bandera;
import Entidades.EntidadesEstaticas.BloqueDePregunta;
import Entidades.EntidadesEstaticas.BloqueSolido;
import Entidades.EntidadesEstaticas.LadrilloSolido;
import Entidades.EntidadesEstaticas.Tuberia;
import Juego.Partida;

public class MarioFactory implements AbstractFactory {

	@Override
	public Jugador crearJugador(int x, int y, Partida partida) {
		return new Jugador(new Sprite("/ImagenesEntidades/Mario.png"), x, y);
	}

	@Override
	public BloqueSolido crearBloqueSolido(int x, int y, Partida partida) {
		return new BloqueSolido(new Sprite("/ImagenesEntidades/Mario/Bloques/BloqueSolido.png"), x, y, this);
	}

	@Override
	public BloqueDePregunta crearBloqueDePregunta(int x, int y, Partida partida) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public LadrilloSolido crearLadrilloSolido(int x, int y, Partida partida) {
		return new LadrilloSolido(new Sprite("/ImagenesEntidades/Mario/Bloques/Ladrillo.png"), x, y, this);
	}

	@Override
	public Tuberia crearTuberia(int x, int y, Partida partida) {
		return new Tuberia(new Sprite("/ImagenesEntidades/Mario/Bloques/Tuberia.png"), x, y, this);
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
		return new PiranhaPlant(new Sprite("/ImagenesEntidades/Mario/Enemigos/PiranhaPlant.png"), x, y, this);
	}

	@Override
	public BuzzyBeetle crearBuzzyBeetle(int x, int y, Partida partida) {
		return new BuzzyBeetle(new Sprite("/ImagenesEntidades/Mario/Enemigos/BuzzyBeetle.png"), x, y, this);
	}

	@Override
	public Spiny crearSpiny(int x, int y, Partida partida) {
		return new Spiny(new Sprite("/ImagenesEntidades/Mario/Enemigos/Spiny.png"), x, y, this);
	}

	@Override
	public Lakitu crearLakitu(int x, int y, Partida partida) {
		return new Lakitu(new Sprite("/ImagenesEntidades/Mario/Enemigos/Lakitu.png"), x, y, this);
	}

	@Override
	public KoopaTroopa crearKoopaTroopa(int x, int y, Partida partida) {
		return new KoopaTroopa(new Sprite("/ImagenesEntidades/Mario/Enemigos/KoopaTroopa.png"), x, y, this);
	}

	@Override
	public Goomba crearGoomba(int x, int y, Partida partida) {
		return new Goomba(new Sprite("/ImagenesEntidades/Mario/Enemigos/Goomba.png"), x, y, this);
	}
	
	public String toString() {
		return "Mario";
	}
	
}
