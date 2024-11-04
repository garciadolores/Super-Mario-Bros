package Entidades.EntidadesDinamicas;

import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Vistas.Observer;
import Vistas.ObserverEntidades;

import java.awt.Rectangle;

import Entidades.EntidadesDinamicas.Enemigos.*;
import Entidades.EntidadesEstaticas.LadrilloSolido;

public class BolaDeFuego extends EntidadDinamica{
    Observer observer;
    AbstractFactory factory;
    private int velocidadX = 6;
    private float velocidadY = 1;
    private int posXInicial;
    private boolean direccion;

    public BolaDeFuego(Sprite sprite, int x, int y, boolean direccion){
        super(sprite, x, y);
        alto = 8;
        ancho = 8;
        this.direccion = direccion;
        if(!direccion){
            velocidadX *= -1;
        }
        posXInicial = x;
    }
    @Override
    public int getPosX() {
        return x;
    }

    @Override
    public float getPosY() {
        return y;
    }

    public void setVelY(float velY){
        velocidadY = velY;
    }

    @Override
    public void setObserver(Observer observerEntidad) {
        observer = observerEntidad;
    }

    public Observer getObserver(){
        return observer;
    }

    private void gravedad(){
        velocidadY += 0.5f;
    }

    public int getPosXInicial() {
        return posXInicial;
    }

    public int getVelocidadX() {
        return velocidadX;
    }

    public void tick(){
        x += velocidadX;
        y += velocidadY;

        if(velocidadY < 3){
            gravedad();
        }

        this.observer.actualizar();
    }

    public Rectangle getBounds(){
        return new Rectangle(x,(int)y,16,16);
    }
    
    public Rectangle getBoundsLateral(){
        return new Rectangle(x-1,(int)y+4,14,8);
    }

    public void recibirDanio(Goomba goomba){
        if (getBounds().intersects(goomba.getBounds()) && goomba.estaActivo()) {
            Jugador jugador = goomba.getPartida().getJugador();
			jugador.sumarPuntos(60);
			goomba.getPartida().getPanel().eliminarObserver((ObserverEntidades) goomba.getObserver());
			goomba.setEstaActivo(false);
		}
    }

    public void recibirDanio(KoopaTroopa koopa){
        if (getBounds().intersects(koopa.getBounds()) && koopa.estaActivo()) {
            Jugador jugador = koopa.getPartida().getJugador();
			jugador.sumarPuntos(90);
			koopa.getPartida().getPanel().eliminarObserver((ObserverEntidades) koopa.getObserver());
			koopa.setEstaActivo(false);
		}
    }

    public void recibirDanio(BuzzyBeetle buzzy){
        if (getBounds().intersects(buzzy.getBounds())) {
            Jugador jugador = buzzy.getPartida().getJugador();
			jugador.getPartida().getPanel().eliminarObserver((ObserverEntidades) buzzy.getObserver());
			jugador.sumarPuntos(30);
		}
    }

    public void recibirDanio(Lakitu lakitu){
        if (getBounds().intersects(lakitu.getBounds())) {
            Jugador jugador = lakitu.getPartida().getJugador();
			jugador.getPartida().getPanel().eliminarObserver((ObserverEntidades) lakitu.getObserver());
			jugador.sumarPuntos(60);
		}
    }

    public void recibirDanio(PiranhaPlant planta){
        if (getBounds().intersects(planta.getBounds())) {
            Jugador jugador = planta.getPartida().getJugador();
			jugador.getPartida().getPanel().eliminarObserver((ObserverEntidades) planta.getObserver());
			jugador.sumarPuntos(30);
		}
    }

    public void recibirDanio(Spiny spiny){
        if (getBounds().intersects(spiny.getBounds())) {
            Jugador jugador = spiny.getPartida().getJugador();
			jugador.getPartida().getPanel().eliminarObserver((ObserverEntidades) spiny.getObserver());
			jugador.sumarPuntos(60);
		}
    }

    public void tocar(LadrilloSolido ladrillo) {
        /*if (getBounds().intersects(ladrillo.getBounds())) {
			jugador.getPartida().getPanel().eliminarObserver((ObserverEntidades) ladrillo.getObserver());
			
		}*/
    }
}
