package Entidades.EntidadesEstaticas;

import Entidades.EntidadesDinamicas.Enemigos.BuzzyBeetle;
import Entidades.EntidadesDinamicas.Enemigos.Goomba;
import Entidades.EntidadesDinamicas.Enemigos.KoopaTroopa;
import Entidades.EntidadesDinamicas.Enemigos.Lakitu;
import Entidades.EntidadesDinamicas.Enemigos.PiranhaPlant;
import Entidades.EntidadesDinamicas.Enemigos.Spiny;
import Entidades.EntidadesDinamicas.BolaDeFuego;
import Entidades.EntidadesDinamicas.Jugador;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Vistas.Observer;

public class Vacio extends EntidadEstatica {
	protected Observer observer;
	protected int posicionX;
	protected int posicionY;
	protected AbstractFactory fabrica;

	public Vacio(Sprite sprite, int x, int y, AbstractFactory factory) {
		super(sprite, x, y);
		posicionX = x;
		posicionY = y;
		fabrica = factory;
	}

	@Override
	public Sprite getSprite() {
		return new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/Bloques/Vacio.png");
	}

	@Override
	public int getPosX() {
		return posicionX;
	}

	@Override
	public float getPosY() {
		return posicionY;
	}

	public void registrarObserver(Observer observerEntidad) {
		observer = observerEntidad;
	}

	public Observer getObserver() {
		return observer;
	}

	@Override
	public void setObserver(Observer observerEntidad) {
		observer = observerEntidad;
	}

	@Override
	public void visitar(Jugador jugador) {
		jugador.golpear(this);
	}

	@Override
	public void tocar(BuzzyBeetle buzzyBeetle) {
		
	}

	@Override
	public void tocar(Goomba goomba) {

	}

	@Override
	public void tocar(KoopaTroopa koopa) {
		
	}

	@Override
	public void tocar(Lakitu lakitu) {
		
	}

	@Override
	public void tocar(PiranhaPlant plant) {
		
	}

	@Override
	public void tocar(Spiny spiny) {
		
	}

	
	public void visitar(BolaDeFuego bola){
		bola.tocar(this);
	}

}
