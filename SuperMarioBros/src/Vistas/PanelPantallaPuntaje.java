package Vistas;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import java.awt.BorderLayout; 
import java.awt.Font;
import java.util.List;

public class PanelPantallaPuntaje extends JPanel  {
    //atributos
    private JTextArea areaPuntajes;
    
    //constructor
    public PanelPantallaPuntaje(ControladorVistas controladorVistas){
        /*setLayout(new BorderLayout());
        setSize(ConstantesVistas.PANEL_ANCHO, ConstantesVistas.PANEL_ALTO);
        // aca se pone el titulo
        JLabel titulo = new JLabel("Top 5 Puntajes");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        add(titulo, BorderLayout.NORTH);

        // aca el area para mostrarlo 
        areaPuntajes = new JTextArea();
        areaPuntajes.setEditable(false);
        areaPuntajes.setFont(new Font("Monospaced", Font.PLAIN, 16));
        add(new JScrollPane(areaPuntajes), BorderLayout.CENTER);
        setLayout(new BorderLayout());*/
        //setSize(ConstantesVistas.PANEL_ANCHO_PUNTAJE, ConstantesVistas.PANEL_ALTO_PUNTAJE);

        /*// aca se pone el titulo
        JLabel titulo = new JLabel("Ranking Top 5 Jugadores");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20)); // Ajusta el tamaño si es necesario
        add(titulo, BorderLayout.NORTH);

        // aca el area para mostrarlo
        areaPuntajes = new JTextArea();
        areaPuntajes.setEditable(false);
        areaPuntajes.setFont(new Font("Monospaced", Font.PLAIN, 14)); 
        add(new JScrollPane(areaPuntajes), BorderLayout.CENTER);
        // Aca pongo el botón para cerrarlo
        JButton cerrar = new JButton("Cerrar");
        cerrar.addActionListener(e -> controladorVistas.mostrarPantallaInicial()); 
        add(cerrar, BorderLayout.SOUTH);*/
    }
    public void mostrarPuntajes(List<String> puntajes) {
        StringBuilder sb = new StringBuilder();
        for (String puntaje : puntajes) {
            sb.append(puntaje).append("\n");
        }
        areaPuntajes.setText(sb.toString());
    }
}
