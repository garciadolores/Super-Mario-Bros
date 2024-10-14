package Comportamiento;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import Entidades.EntidadesDinamicas.Jugador;
import Entidades.EntidadesDinamicas.Enemigos.*;
import Entidades.EntidadesEstaticas.*;
import Fabricas.AbstractFactory;
import Fabricas.Sprite;
import Juego.Partida;

public class GeneradorNivel {
	protected AbstractFactory fabrica;
	public static final int TAMANIO_BLOQUE = 32; // Tamaño de cada bloque (32x32 píxeles, por ejemplo)
	static String rutaArchivo = "/Juego/nivelMario.txt"; 
	
	public GeneradorNivel(AbstractFactory fabrica) {
		this.fabrica = fabrica;
	}
	
	public void cambiarFabrica(AbstractFactory fabrica) {
		this.fabrica = fabrica;
	}
	
	public Partida generarNivel() {
		Partida partidaActual = new Partida();
        try (InputStream is = getClass().getResourceAsStream(rutaArchivo);
             BufferedReader br = new BufferedReader(new InputStreamReader(is))) {

            String linea;
            int fila = 0;  // Controla la fila en la que estamos

            while ((linea = br.readLine()) != null) {
                for (int col = 0; col < linea.length(); col++) {
                    char simbolo = linea.charAt(col);
                    int x = col * TAMANIO_BLOQUE;
                    int y = fila * TAMANIO_BLOQUE;

                    // Crear entidad según el símbolo
                    switch (simbolo) {
                        case 'I':
                            crearJugador(0, 100, partidaActual);
                            break;
                        case '#':
                            //crearBloqueSolido(x, y, partidaActual);
                            break;
                        case 'S':
                            //crearLadrilloSolido(x, y, partidaActual);
                            break;
                        case 'T':
                            //crearTuberia(x, y, partidaActual);
                            break;
                        case 'G':
                            //crearGoomba(x, 100, partidaActual);
                            break;
                        case 'P':
                            //crearPiranhaPlant(x, y, partidaActual);
                            break;
                        case 'K':
                            //crearKoopaTroopa(x, 100, partidaActual);
                            break;
                        case 'V':
                            //crearVacio(x, y, partidaActual);
                            break;
                        case 'L':
                        	//crearLakitu(x, y, partidaActual);
                        case 'B':
                        	//crearBuzzyBeetle(x, 100, partidaActual);
                        case 'Y':
                        	//crearSpiny(x, y, partidaActual);
                        default:
                            // No hacer nada para otros caracteres
                            break;
                    }
                }
                fila++;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
        return partidaActual;
    }
			
			// Métodos para crear las entidades del juego
			public static void crearLakitu(int x, int y, Partida partida) {
				partida.getEnemigos().addLast(new Lakitu(new Sprite("/Imagenes/Lakitu.png"), x, y));
			}
			
			public static void crearBuzzyBeetle(int x, int y, Partida partida) {
				partida.getEnemigos().addLast(new BuzzyBeetle(new Sprite("/Imagenes/BuzzyBeetle.png"), x, y));
			}
			
			public static void crearSpiny(int x, int y, Partida partida) {
				partida.getEnemigos().addLast(new Spiny(new Sprite("/Imagenes/Spiny.png"), x, y));
			}
			
			public static void crearJugador(int x, int y, Partida partida) {
			    partida.agregarJugador(new Jugador(new Sprite("/Imagenes/Mario.png"), x, y));
			}
			
			public static void crearBloqueSolido(int x, int y, Partida partida) {
			    partida.getBloques().addLast(new BloqueSolido(new Sprite("/Imagenes/BloqueSolido.png"), x, y));
			}
			
			public static void crearLadrilloSolido(int x, int y, Partida partida) {
				partida.getBloques().addLast(new LadrilloSolido(new Sprite("/Imagenes/Ladrillo.png"), x, y));
			}
			
			public static void crearTuberia(int x, int y, Partida partida) {
			    partida.getBloques().addLast(new Tuberia(new Sprite("/Imagenes/Tuberia.png"), x, y));
			}
			
			public static void crearGoomba(int x, int y, Partida partida) {
			    partida.getEnemigos().addLast(new Goomba(new Sprite("/Imagenes/Goomba.png"), x, y));
			}
			
			public static void crearPiranhaPlant(int x, int y, Partida partida) {
				partida.getEnemigos().addLast(new PiranhaPlant(new Sprite("/Imagenes/PiranhaPlant.png"), x, y));
			}
			
			public static void crearKoopaTroopa(int x, int y, Partida partida) {
				partida.getEnemigos().addLast(new KoopaTroopa(new Sprite("/Imagenes/KoopaTroopa.png"), x, y));
			}
			
			public static void crearVacio(int x, int y, Partida partida) {
			    partida.getBloques().addLast(new Vacio(new Sprite("/Imagenes/Vacio.png"), x, y));
			}
}
