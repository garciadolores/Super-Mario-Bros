package Comportamiento;

import java.io.BufferedInputStream;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

import Fabricas.AbstractFactory;

public class Musica {
	private Clip musicaDeFondo;
	private Clip musicaDeQuedaPocoTiempo;
	private boolean musicaActiva;
	private long pausa;
	private AbstractFactory fabrica;
	
	public Musica() {
		musicaActiva = true;
		pausa = 0;
	}
	
	public void setFabrica(AbstractFactory factory) {
		fabrica = factory;
	}
	
	public void reproducirMusicaDeFondo() {
		try {
			 if (musicaDeFondo == null || !musicaDeFondo.isOpen()) {
	                BufferedInputStream buffered_stream = new BufferedInputStream(
	                    getClass().getResourceAsStream("/Comportamiento/Canciones/"+fabrica.toString()+"/musicaDeFondo.wav")
	                );
	                AudioInputStream audio_stream = AudioSystem.getAudioInputStream(buffered_stream);
	                musicaDeFondo = AudioSystem.getClip();
	                musicaDeFondo.open(audio_stream);
	                musicaDeFondo.loop(Clip.LOOP_CONTINUOUSLY);
	            } else {
	            	musicaDeFondo.setMicrosecondPosition(pausa);
	            	musicaDeFondo.start();
	            }
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void pausarMusicaDeFondo() {
        if (musicaDeFondo != null && musicaDeFondo.isRunning()) {
        	pausa = musicaDeFondo.getMicrosecondPosition();
        	musicaDeFondo.stop();
        }
	}
	
    public void detenerMusicaDeFondo() {
        if (musicaDeFondo != null) {
        	musicaDeFondo.stop();
            musicaDeFondo.close();
            pausa = 0;
        }
    }
    
    public void reproducirSonido(String efecto) {
        if (!musicaActiva) return;

        try {
            BufferedInputStream buffered_stream = new BufferedInputStream(
                getClass().getResourceAsStream("/Comportamiento/Canciones/Mario/" + efecto + ".wav")
            );
            AudioInputStream audio_stream = AudioSystem.getAudioInputStream(buffered_stream);
            Clip efecto_sonido = AudioSystem.getClip();
            efecto_sonido.open(audio_stream);
            efecto_sonido.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void reproducirMusicaDeQuedaPocoTiempo() {
        if (!musicaActiva) return;

        try {
            BufferedInputStream buffered_stream = new BufferedInputStream(
                getClass().getResourceAsStream("/Comportamiento/Canciones/Mario/quedaPocoTiempo.wav")
            );
            AudioInputStream audio_stream = AudioSystem.getAudioInputStream(buffered_stream);
            musicaDeQuedaPocoTiempo = AudioSystem.getClip(); 
            musicaDeQuedaPocoTiempo.open(audio_stream);
            musicaDeQuedaPocoTiempo.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void detenerMusicaDeQuedaPocoTiempo() {
        if (musicaDeQuedaPocoTiempo != null && musicaDeQuedaPocoTiempo.isRunning()) {
        	musicaDeQuedaPocoTiempo.stop();
        	musicaDeQuedaPocoTiempo.close();
        }
    }
    
    public void reproducirMusica() {
        musicaActiva = true;
        reproducirMusicaDeFondo();
    }

    public void detenerMusica() {
        musicaActiva = false;
        detenerMusicaDeFondo();
    }
}