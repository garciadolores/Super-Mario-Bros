package Fabricas;

import Juego.Partida;
import Entidades.EntidadesDinamicas.*;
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
import Entidades.EntidadesEstaticas.*;

public interface AbstractFactory {
	public Jugador crearJugador(int x, int y, Partida partida);

	public BloqueSolido crearBloqueSolido(int x, int y, Partida partida);

	public BloqueDePregunta crearBloqueDePregunta(int x, int y, Partida partida, PowerUp powerUp);

	public LadrilloSolido crearLadrilloSolido(int x, int y, Partida partida);

	public TuberiaCuerpo crearTuberiaCuerpo(int x, int y, Partida partida);

	public TuberiaTope crearTuberiaTope(int x, int y, Partida partida);

	public Bandera crearBandera(int x, int y, Partida partida);

	public Vacio crearVacio(int x, int y, Partida partida);

	public ChampinonVerde crearChampinonVerde(int x, int y, Partida partida);

	public SuperChampinon crearSuperChampinon(int x, int y, Partida partida);

	public Estrella crearEstrella(int x, int y, Partida partida);

	public FlorDeFuego crearFlorDeFuego(int x, int y, Partida partida);

	public Moneda crearMoneda(int x, int y, Partida partida);

	public PiranhaPlant crearPiranhaPlant(int x, int y, Partida partida);

	public BuzzyBeetle crearBuzzyBeetle(int x, int y, Partida partida);

	public Spiny crearSpiny(int x, int y, Partida partida);

	public Lakitu crearLakitu(int x, int y, Partida partida);

	public KoopaTroopa crearKoopaTroopa(int x, int y, Partida partida);

	public Goomba crearGoomba(int x, int y, Partida partida);

	public String toString();
}
