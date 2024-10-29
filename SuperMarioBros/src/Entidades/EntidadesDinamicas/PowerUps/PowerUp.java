package Entidades.EntidadesDinamicas.PowerUps;

import Comportamiento.Visitor;
import Entidades.EntidadesDinamicas.EntidadDinamica;
import Entidades.EntidadesDinamicas.Jugador;
import Fabricas.Sprite;
import Vistas.Observer;

public abstract class PowerUp extends EntidadDinamica implements Runnable {
	private boolean atravezable = true;
	// protected Observer observer;
	protected int velocidadX;
	protected float velocidadY;
	private boolean sube = false;
	private int posFinal;
	private Thread thread;
	private boolean running;

	protected PowerUp(Sprite sprite, int x, int y) {
		super(sprite, x, y);
		posFinal = y - 32;
	}

	public abstract void visitar(Jugador jugador);

	public abstract Observer getObserver();

	public abstract void tick();

	public abstract void subir();

	public void run() {
		while (running) {
			tick();
			try {
				Thread.sleep(16); // Control de FPS (aprox. 60 FPS)
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	public synchronized void start() {
		running = true;
		if (thread == null) {
			thread = new Thread(this);
			thread.start();
		}
	}

	public synchronized void stop() {
		running = false;
	}

	public void setSube(boolean sube) {
		this.sube = sube;
	}
}
