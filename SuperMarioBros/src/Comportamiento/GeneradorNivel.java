package Comportamiento;

import Fabricas.AbstractFactory;
import Juego.Partida;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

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
                    int y = fila * TAMANIO_BLOQUE - 16;

                    // Crear entidad según el símbolo
                    switch (simbolo) {
                        case 'I':
                            crearJugador(x, y, partidaActual);
                            break;
                        case '#':
                           crearBloqueSolido(x, y, partidaActual);
                            break;
                        case 'P':
                            crearPiranhaPlant(x, y, partidaActual);
                            break;
                        case 'K':
                           crearKoopaTroopa(x, y, partidaActual);
                            break;
                        case 'V':
                           crearVacio(x, y, partidaActual);
                            break;
                        case 'L':
                        	crearLakitu(x, y, partidaActual);
                        	break;
                        case 'B':
                        	crearBuzzyBeetle(x, y, partidaActual);
                        	break;
                        case 'Y':
                        	crearSpiny(x, y, partidaActual);
                        	break;
                        case 'S':
                           crearLadrilloSolido(x, y, partidaActual);
                            break;
                        case 'C':
                            crearTuberiaCuerpo(x, y, partidaActual);
                            break;
                        case 'T':
                            crearTuberiaTope(x, y, partidaActual);
                            break;
                        case 'G':
                            crearGoomba(x, y, partidaActual);
                            break;
                        case '0':
                        	crearBloquePregunta(x, y, partidaActual);   
                        	break;
                        case '1':
                            crearChampinonVerde(x, y, partidaActual);
                            break;
                        case '2':
                            crearSuperChampinon(x, y, partidaActual);
                            break;
                        case '3':
                            crearFlorDeFuego(x, y, partidaActual);
                            break;
                        case '4':
                            crearMoneda(x, y, partidaActual);
                            break;
                        case '5':
                        	crearEstrella(x, y, partidaActual);
                        	break;
                        	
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
			
			public void crearPiranhaPlant(int x, int y, Partida partida) {
				partida.getEnemigos().addLast(fabrica.crearPiranhaPlant(x, y, partida));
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
			
			public void crearTuberiaTope(int x, int y, Partida partida) {
			    partida.getBloques().addLast(fabrica.crearTuberiaTope(x, y, partida));
			}
			
			public void crearTuberiaCuerpo(int x, int y, Partida partida) {
			    partida.getBloques().addLast(fabrica.crearTuberiaCuerpo(x, y, partida));
			}
			
			public void crearGoomba(int x, int y, Partida partida) {
			    partida.getEnemigos().addLast(fabrica.crearGoomba(x, y, partida));
			}
			
			public void crearKoopaTroopa(int x, int y, Partida partida) {
				partida.getEnemigos().addLast(fabrica.crearKoopaTroopa(x, y, partida));
			}
			
			public void crearVacio(int x, int y, Partida partida) {
			    partida.getBloques().addLast(fabrica.crearVacio(x, y, partida));
			}

            public void crearEstrella(int x, int y, Partida partida) {
				partida.getPowerUps().addLast(fabrica.crearEstrella(x, y, partida));
			}
			
			public void crearChampinonVerde(int x, int y, Partida partida) {
				partida.getPowerUps().addLast(fabrica.crearChampinonVerde(x, y, partida));
			}
			
			public void crearSuperChampinon(int x, int y, Partida partida) {
				partida.getPowerUps().addLast(fabrica.crearSuperChampinon(x, y, partida));
			}
			
			public void crearFlorDeFuego(int x, int y, Partida partida) {
				partida.getPowerUps().addLast(fabrica.crearFlorDeFuego(x, y, partida));
			}
			
			public void crearMoneda(int x, int y, Partida partida) {
				partida.getPowerUps().addLast(fabrica.crearMoneda(x, y, partida));
			}

            public void crearBloquePregunta(int x, int y, Partida partida) {
				partida.getBloques().addLast(fabrica.crearBloqueDePregunta(x, y, partida));
			}
}