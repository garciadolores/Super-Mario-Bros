package Comportamiento;

public class Temporizador {
    private int tiempo, contador;
    private boolean activo;

    public Temporizador(int tiempo){
        this.tiempo = tiempo;
        contador = 60;
        activo = false;
    }

    public Temporizador(){
        this(300);
    }
    
    public void reiniciarTemporizador() {
    	tiempo = 300;
    }

    public int getTiempo(){
        return tiempo;
    }

    public void setTiempo(int tiempo){
        this.tiempo = tiempo;
    }

    public boolean getActivo(){
        return activo;
    }
    public void setActivo(boolean activo){
        this.activo = activo;
    }

    public void tick(){
    	if (activo) {
	        contador--;
	        if(contador == 0){
	            tiempo--;
	            contador = 60;
	        }
    	}
    }
}
