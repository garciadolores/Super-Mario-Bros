package Comportamiento;

import Vistas.ObserverJugador;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import Entidades.EntidadesDinamicas.Jugador;
import Juego.Partida;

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
    		jugador.setVelY(-10);
    		presionada[0]= true;
    	}
    	
    	if(key == KeyEvent.VK_A) {
    		System.out.println("A");
    		jugador.setVelX(-5);
    		presionada[1]= true;
    	}
    	
    	if(key == KeyEvent.VK_D) {
    		jugador.setVelX(5);
    		System.out.println("D");
    		presionada[2]= true;
    	}
    }
    public void keyReleased(KeyEvent e) {
    	int key = e.getKeyCode();
    	Jugador jugador = partida.getJugador();
    	
    	if(key == KeyEvent.VK_W) {
    		presionada[0]= false;
    	}
    	
    	if(key == KeyEvent.VK_A) {
    		jugador.setVelX(0);
    		presionada[1]= false;
    	}
    	
    	if(key == KeyEvent.VK_D) {
    		jugador.setVelX(0);
    		presionada[2]= false;
    	}
    	
    	if(!presionada[1] && !presionada[2]) {
    		jugador.setVelX(0);
		}
    }
    
    
    
    
    
}
