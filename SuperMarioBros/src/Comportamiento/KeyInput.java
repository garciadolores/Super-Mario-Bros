package Comportamiento;

import Entidades.EntidadesDinamicas.Jugador;
import Juego.Partida;
import Vistas.ObserverJugador;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class KeyInput extends KeyAdapter{
    protected boolean[] presionada = new boolean[4];
    protected ObserverJugador observer;
    protected Partida partida;
    protected Musica musica;
    
    public KeyInput(Partida partida, Musica mus) {
    	this.partida = partida;
    	musica = mus;
    }
    
    public void keyPressed(KeyEvent e) {
    	int key = e.getKeyCode();
    	Jugador jugador = partida.getJugador();
    	
    	if(key == KeyEvent.VK_ESCAPE) {
			System.exit(0);
		}
    	
    	if(key == KeyEvent.VK_W) {
			if (!jugador.getEnElAire() && !jugador.getMovimientoBloqueado()){
				jugador.setVelY(-10);
				presionada[0] = true;
				musica.reproducirSonido("saltando");
				jugador.getEstadoActual().setSpriteSaltando();
				jugador.setEnElAire(true);
				
				if (presionada[1] == true)
					jugador.getEstadoActual().setSpriteSaltandoIzquierda();
				else if (presionada[2] == true)
					jugador.getEstadoActual().setSpriteSaltando();
			}
    	}
    	
    	if(key == KeyEvent.VK_A) {
    		if (!jugador.getMovimientoBloqueado())
	    		jugador.setVelX(-5);
	    		jugador.getEstadoActual().setSpriteMoviendoseAIzquierda();
	    		presionada[1]= true;
    	}
    	
    	if(key == KeyEvent.VK_D) {
    		if (!jugador.getMovimientoBloqueado())
	    		jugador.setVelX(5);
	    		jugador.getEstadoActual().setSpriteMoviendoseADerecha();
	    		presionada[2]= true;
    	}
    }
	
    public void keyReleased(KeyEvent e) {
    	int key = e.getKeyCode();
    	Jugador jugador = partida.getJugador();
    	
    	if(key == KeyEvent.VK_W) {
    		presionada[0]= false;
    		jugador.getEstadoActual().setSpriteEstaticoDerecha();
    		
    		if (presionada[1] == true)
    			jugador.getEstadoActual().setSpriteMoviendoseAIzquierda();
    		else if (presionada[2] == true)
    			jugador.getEstadoActual().setSpriteMoviendoseADerecha();
    	}
    	
    	if(key == KeyEvent.VK_A) {
    		jugador.setVelX(0);
    		presionada[1]= false;
    		jugador.getEstadoActual().setSpriteEstaticoDerecha();
    	}
    	
    	if(key == KeyEvent.VK_D) {
    		jugador.setVelX(0);
			jugador.getEstadoActual().setSpriteEstaticoDerecha();
    		presionada[2]= false;
    	}
    	
    	if(!presionada[1] && !presionada[2]) {
    		jugador.setVelX(0);
		}
    }
}