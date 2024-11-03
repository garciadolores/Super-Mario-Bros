package Comportamiento;

import Fabricas.AbstractFactory;
import Juego.Partida;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import Entidades.EntidadesDinamicas.PowerUps.ChampinonVerde;
import Entidades.EntidadesDinamicas.PowerUps.Estrella;
import Entidades.EntidadesDinamicas.PowerUps.FlorDeFuego;
import Entidades.EntidadesDinamicas.PowerUps.Moneda;
import Entidades.EntidadesDinamicas.PowerUps.PowerUp;
import Entidades.EntidadesDinamicas.PowerUps.SuperChampinon;

public class GeneradorNivel {
	protected AbstractFactory fabrica;
	public static final int TAMANIO_BLOQUE = 32; // Tamaño de cada bloque (32x32 píxeles, por ejemplo)
	// public int contador = 1;
	public String rutaArchivo;

	public GeneradorNivel(AbstractFactory fabrica, String rutaArch) {
		this.fabrica = fabrica;
		// contador = cont;
		rutaArchivo = rutaArch;
	}

	public void cambiarFabrica(AbstractFactory fabrica) {
		this.fabrica = fabrica;
	}

	// public String linkRutaArchivo(int numeroDeRuta) {
	// return "/Juego/nivelMario-" + numeroDeRuta + ".txt";
	// }

	public String getRutaArchivo() {
		return rutaArchivo;
	}

	public void setRutaArchivo(String rutaArch) {
		rutaArchivo = rutaArch;
	}

	// public void setContador(int cont) {
	// contador = cont;
	// }

	// public int getContador() {
	// return contador;
	// }

	public Partida generarNivel() {
		Partida partidaActual = new Partida();

		// try (InputStream is =
		// getClass().getResourceAsStream(linkRutaArchivo(getContador()));
		try (InputStream is = getClass().getResourceAsStream(getRutaArchivo());
				BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
			String linea;
			int fila = 0; // Controla la fila en la que estamos

			while ((linea = br.readLine()) != null) {
				for (int col = 0; col < linea.length(); col++) {
					char simbolo = linea.charAt(col);
					int x = col * TAMANIO_BLOQUE;
					int y = fila * TAMANIO_BLOQUE - 16;

					// Crear entidad según el símbolo
					switch (simbolo) {

						// jugador
						case 'J':
							crearJugador(x, y, partidaActual);
							break;

						// plataformas
						case '#':
							crearBloqueSolido(x, y, partidaActual);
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
						case 'V':
							crearVacio(x, y, partidaActual);
							break;
						case 'F':
							crearBandera(x, y, partidaActual);
							break;

						// enemigos
						case 'G':
							crearGoomba(x, y, partidaActual);
							break;
						case 'P':
							crearPiranhaPlant(x, y, partidaActual);
							break;
						case 'K':
							crearKoopaTroopa(x, y, partidaActual);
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

						// bloques de pregunta con power ups
						case 'A':
							crearBloquePregunta(x, y, partidaActual, crearChampinonVerde(x, y, partidaActual));
							break;
						case 'E':
							crearBloquePregunta(x, y, partidaActual, crearSuperChampinon(x, y, partidaActual));
							break;
						case 'I':
							crearBloquePregunta(x, y, partidaActual, crearFlorDeFuego(x, y, partidaActual));
							break;
						case 'O':
							crearBloquePregunta(x, y, partidaActual, crearMoneda(x, y, partidaActual));
							break;
						case 'U':
							crearBloquePregunta(x, y, partidaActual, crearEstrella(x, y, partidaActual));
							break;

						// power ups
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

	public void crearPiranhaPlant(int x, int y, Partida partida) {
		partida.getEnemigos().addLast(fabrica.crearPiranhaPlant(x, y, partida));
	}

	public void crearKoopaTroopa(int x, int y, Partida partida) {
		partida.getEnemigos().addLast(fabrica.crearKoopaTroopa(x, y, partida));
	}

	public void crearVacio(int x, int y, Partida partida) {
		partida.getBloques().addLast(fabrica.crearVacio(x, y, partida));
	}

	public Estrella crearEstrella(int x, int y, Partida partida) {
		Estrella aux = fabrica.crearEstrella(x, y, partida);
		partida.getPowerUps().addLast(aux);
		return aux;
	}

	public ChampinonVerde crearChampinonVerde(int x, int y, Partida partida) {
		ChampinonVerde aux = fabrica.crearChampinonVerde(x, y, partida);
		partida.getPowerUps().addLast(aux);
		return aux;
	}

	public SuperChampinon crearSuperChampinon(int x, int y, Partida partida) {
		SuperChampinon aux = fabrica.crearSuperChampinon(x, y, partida);
		partida.getPowerUps().addLast(aux);
		return aux;
	}

	public FlorDeFuego crearFlorDeFuego(int x, int y, Partida partida) {
		FlorDeFuego aux = fabrica.crearFlorDeFuego(x, y, partida);
		partida.getPowerUps().addLast(aux);
		return aux;
	}

	public Moneda crearMoneda(int x, int y, Partida partida) {
		Moneda aux = fabrica.crearMoneda(x, y, partida);
		partida.getPowerUps().addLast(aux);
		return aux;
	}

	public void crearBloquePregunta(int x, int y, Partida partida, PowerUp powerUp) {
		partida.getBloques().addLast(fabrica.crearBloqueDePregunta(x, y, partida, powerUp));
	}

	public void crearBandera(int x, int y, Partida partida) {
		partida.getBloques().addLast(fabrica.crearBandera(x, y, partida));
	}
}