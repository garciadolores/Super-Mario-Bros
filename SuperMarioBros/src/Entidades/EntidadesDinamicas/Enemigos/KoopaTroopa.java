package Entidades.EntidadesDinamicas.Enemigos;

import Comportamiento.Visitor;
import Entidades.EntidadesDinamicas.Enemigos.KoopaTroopa.EstadosKoopaTroopa;
import Entidades.EntidadesDinamicas.BolaDeFuego;
import Entidades.EntidadesDinamicas.Jugador;
import Entidades.EntidadesEstaticas.EntidadEstatica;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Juego.Partida;
import Vistas.Observer;

public class KoopaTroopa extends Enemigo implements Visitor {
	protected Observer observer;
	protected int posicionX;
	protected float posicionY;
	protected AbstractFactory fabrica;
	protected EstadosKoopaTroopa estado;
	protected boolean activo = true;
	protected int golpes;

	public KoopaTroopa(Sprite sprite, int x, int y, Partida partida, AbstractFactory factory) {
		super(sprite, x, y, partida);
		posicionX = x;
		posicionY = y;
		fabrica = factory;
		this.estado = new EstadoKPNormal(this);
		golpes = 1;
	}

	public interface EstadosKoopaTroopa {

		//void tick();

		String stringSprite();

	}

	public void setEstaActivo(boolean esta) {
		activo = esta;
	}

	public boolean estaActivo() {
		return activo;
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
	public void setObserver(Observer observerEntidad) {
		observer = observerEntidad;
	}

	public void agregarGolpes(){
		golpes++;
	}

	public int getGolpes(){
		return golpes;
	}

	public void tick() {
		posicionX = posicionX + velocidadX;
		posicionY = posicionY + velocidadY;

		gravedad();

		this.observer.actualizar();
	}

	@Override
	public void visitar(Jugador jugador) {
		jugador.recibirDanio(this);
	}

	public void visitar(EntidadEstatica bloque) {
		bloque.tocar(this);
	}

	public void visitar(BolaDeFuego bola){
		bola.recibirDanio(this);
	}

	public boolean getActivo(){
		return activo;
	}

	public void impacto(){
		if(activo){
			estado = new EstadoKPRetraido(this);
			velocidadX = 0;
			activo = false;
		}
	}
}
