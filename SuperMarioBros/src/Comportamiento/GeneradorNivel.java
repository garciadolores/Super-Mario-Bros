package Comportamiento;

import java.io.BufferedReader;
//import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

//import Entidades.EntidadesDinamicas.Jugador;
//import Entidades.EntidadesDinamicas.Enemigos.*;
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
                            crearJugador(x, 100, partidaActual);
                            break;
                        case '#':
                           crearBloqueSolido(x, 71, partidaActual);
                            break;
                        case 'S':
                           crearLadrilloSolido(450, 200, partidaActual);
                            break;
                        case 'T':
                            crearTuberia(350, 100, partidaActual);
                            break;
                        case 'G':
                            crearGoomba(100, 100, partidaActual);
                            break;
                        case 'P':
                            crearPiranhaPlant(350, 118, partidaActual);
                            break;
                        case 'K':
                           crearKoopaTroopa(200, 100, partidaActual);
                            break;
                        case 'V':
                            //crearVacio(x, y, partidaActual);
                            break;
                        case 'L':
                        	crearLakitu(32, 300, partidaActual);
                        case 'B':
                        	crearBuzzyBeetle(150, 100, partidaActual);
                        case 'Y':
                        	crearSpiny(x, y, partidaActual);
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
			public void crearLakitu(int x, int y, Partida partida) {
				partida.getEnemigos().addLast(fabrica.crearLakitu(x, y, partida));
			}
			
			public void crearBuzzyBeetle(int x, int y, Partida partida) {
				partida.getEnemigos().addLast(fabrica.crearBuzzyBeetle(x, y, partida));
			}
			
			public void crearSpiny(int x, int y, Partida partida) {
				partida.getEnemigos().addLast(fabrica.crearSpiny(x, y, partida));
			}
			
			public void crearJugador(int x, int y, Partida partida) {
			    partida.agregarJugador(fabrica.crearJugador(x, y, partida));
			}
			
			public void crearBloqueSolido(int x, int y, Partida partida) {
			    partida.getBloques().addLast(fabrica.crearBloqueSolido(x, y, partida));
			}
			
			public void crearLadrilloSolido(int x, int y, Partida partida) {
				partida.getBloques().addLast(fabrica.crearLadrilloSolido(x, y, partida));
			}
			
			public void crearTuberia(int x, int y, Partida partida) {
			    partida.getBloques().addLast(fabrica.crearTuberia(x, y, partida));
			}
			
			public void crearGoomba(int x, int y, Partida partida) {
			    partida.getEnemigos().addLast(fabrica.crearGoomba(x, y, partida));
			}
			
			public void crearPiranhaPlant(int x, int y, Partida partida) {
				partida.getEnemigos().addLast(fabrica.crearPiranhaPlant(x, y, partida));
			}
			
			public void crearKoopaTroopa(int x, int y, Partida partida) {
				partida.getEnemigos().addLast(fabrica.crearKoopaTroopa(x, y, partida));
			}
			
			public void crearVacio(int x, int y, Partida partida) {
			    partida.getBloques().addLast(new Vacio(new Sprite("/Imagenes/Vacio.png"), x, y));
			}
}
