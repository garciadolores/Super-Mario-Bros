package Entidades.EntidadesDinamicas.Enemigos;

import Comportamiento.Visitor;
import Entidades.EntidadesDinamicas.Jugador;
import Entidades.EntidadesDinamicas.Enemigos.KoopaTroopa.EstadosKoopaTroopa;
import Entidades.EntidadesEstaticas.EntidadEstatica;
import Entidades.EntidadesDinamicas.Jugador;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Juego.Partida;
import Vistas.Observer;

public class KoopaTroopa extends Enemigo implements Visitor{
	protected Observer observer;
	protected int posicionX;
	protected float posicionY;
	protected AbstractFactory fabrica;
	protected EstadosKoopaTroopa estado;

	public KoopaTroopa(Sprite sprite, int x, int y, Partida partida, AbstractFactory factory) {
		super(sprite, x, y, partida);
		posicionX = x;
		posicionY = y;
		fabrica = factory;
		this.estado = new EstadoKPNormal(this);

	}

	public interface EstadosKoopaTroopa {

		void tick();

		String stringSprite();

	}

	@Override
	public int getPosX() {
		return posicionX;
	}

	@Override
	public float getPosY() {
		return posicionY;
	}

	public void setSprite(Sprite sprite) {
		this.sprite = sprite;
	}

	@Override
	public Sprite getSprite() {
		return new Sprite("/ImagenesEntidades/" + fabrica.toString() + "/EstadosKP/" + estado.stringSprite());
	}

	public Observer getObserver() {
		return observer;
	}

	@Override
	public void cambiarDireccion() {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'cambiarDireccion'");
	}
	@Override
	public void setObserver(Observer observerEntidad) {
		observer = observerEntidad;
	}

	public void tick() {
		estado.tick();
	}

	@Override
	public void visitar(Jugador jugador) {
		jugador.recibirDanio(this);
	}
	
	public void visitar(EntidadEstatica bloque) {
		bloque.tocar(this);
	}
}
