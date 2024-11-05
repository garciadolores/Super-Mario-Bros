package Vistas;

import java.awt.BorderLayout;
import java.awt.Dialog;
import java.awt.Dimension;
import java.awt.Font;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import Juego.TopJugadores;

public class PanelPantallaPuntaje extends JPanel {
    protected JDialog dialog;

    public PanelPantallaPuntaje(ControladorDeVistas controladorVistas) {
        // ... inicialización de atributos y componentes ...
        controladorVistas = controladorVistas; // Si necesitas guardar el controlador

        setPreferredSize(new Dimension(300, 200));
    }

    public void mostrarRanking(TopJugadores topJugadores) {
        // 1. Crear el JDialog
        dialog = new JDialog((JFrame) SwingUtilities.getWindowAncestor(this), "Ranking",Dialog.ModalityType.APPLICATION_MODAL);

        // 2. Crear el panel que contendrá el ranking
        JPanel rankingPanel = new JPanel();
        rankingPanel.setLayout(new BoxLayout(rankingPanel, BoxLayout.Y_AXIS)); // O el layout que prefieras

        // 3. Obtener los datos del ranking (de donde los tengas almacenados)
        // String[] nombres = {"Jugador 1", "Jugador 2", "Jugador 3"}; // Ejemplo
        // int[] puntajes = {100, 80, 50}; // Ejemplo

        // 4. Agregar los datos al panel
        topJugadores.acomodar();
        for (int i = 0; i < topJugadores.getRanking().size() & i<5; i++) {
            JLabel label = new JLabel((i+1) + topJugadores.getRanking().get(i).getNombre()+" "  +"  Puntaje " + topJugadores.getRanking().get(i).getPuntaje());
            rankingPanel.add(label);
        }

        // 5. Agregar el panel al diálogo
        dialog.getContentPane().add(rankingPanel);

        // 6. Configurar el diálogo
        dialog.pack(); // Ajustar el tamaño al contenido
        //dialog.setLocationRelativeTo(this);// Centrar el diálogo respecto al panel principal
        dialog.setLocation(850,567);
        dialog.setSize(200, 120);
        dialog.setVisible(true); // Mostrar el diálogo
    }

    public void setDireccion(int x,int y){
        JPanel rankingPanel = new JPanel();
        rankingPanel.setLayout(new BoxLayout(rankingPanel, BoxLayout.Y_AXIS));
        dialog.getContentPane().add(rankingPanel);
        dialog.pack();
        dialog.setLocation(x, y);
        dialog.setSize(200, 120);
        dialog.setVisible(true); // Mostrar el diálogo
    }
}
