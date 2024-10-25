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
    
    public KeyInput(Partida partida) {
    	this.partida = partida;
    }
    
    public void keyPressed(KeyEvent e) {
    	int key = e.getKeyCode();
    	Jugador jugador = partida.getJugador();
    	
    	if(key == KeyEvent.VK_ESCAPE) {
			System.exit(0);
		}
    	
    	if(key == KeyEvent.VK_W) {
			if (!jugador.getEnElAire()){
				jugador.setVelY(-10);
				presionada[0] = true;
				jugador.getEstado().setSpriteSaltando();
				jugador.setEnElAire(true);

				if (presionada[1] == true){
					//jugador.getEstado().setSpriteMoviendoseAIzquierda();
				}else if (presionada[2] == true){
					//jugador.getEstado().setSpriteMoviendoseADerecha();
				}
			}
    	}
    	
    	if(key == KeyEvent.VK_A) {
    		jugador.setVelX(-5);
    		jugador.getEstado().setSpriteMoviendoseAIzquierda();
    		presionada[1]= true;
    	}
    	
    	if(key == KeyEvent.VK_D) {
    		jugador.setVelX(5);
    		//System.out.println("D");
    		jugador.getEstado().setSpriteMoviendoseADerecha();
    		presionada[2]= true;
    	}
    }
	
    public void keyReleased(KeyEvent e) {
    	int key = e.getKeyCode();
    	Jugador jugador = partida.getJugador();
    	
    	if(key == KeyEvent.VK_W) {
    		presionada[0]= false;
    		jugador.getEstado().setSpriteEstaticoDerecha();
			if (presionada[1] == true)
				jugador.getEstado().setSpriteMoviendoseAIzquierda();
			else if (presionada[2] == true)
				jugador.getEstado().setSpriteMoviendoseADerecha();
    	}
    	
    	if(key == KeyEvent.VK_A) {
    		jugador.setVelX(0);
    		presionada[1]= false;
    		jugador.getEstado().setSpriteEstaticoDerecha();
    	}
    	
    	if(key == KeyEvent.VK_D) {
    		jugador.setVelX(0);
			jugador.getEstado().setSpriteEstaticoDerecha();
    		presionada[2]= false;
    	}
    	
    	if(!presionada[1] && !presionada[2]) {
    		jugador.setVelX(0);
		}
    }
    
    
    
    
    
}
