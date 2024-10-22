package Vistas;

import java.util.List;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Font;

public class VentanaRanking  extends JDialog{
    public VentanaRanking(JFrame padre, List<String> puntajes) {
        super(padre, "Ranking Top 5", true);
        setLayout(new BorderLayout());
        setSize(300, 200); 
        setLocationRelativeTo(padre);
        // Aca va el título
        JLabel titulo = new JLabel("Ranking Top 5 Jugadores");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        add(titulo, BorderLayout.NORTH);
        // Aca va el area de puntajes
        JTextArea areaPuntajes = new JTextArea();
        areaPuntajes.setEditable(false);
        areaPuntajes.setFont(new Font("Monospaced", Font.PLAIN, 14));
        StringBuilder sb = new StringBuilder();
        for (String puntaje : puntajes) {
            sb.append(puntaje).append("\n");
        }
        areaPuntajes.setText(sb.toString());
        add(new JScrollPane(areaPuntajes), BorderLayout.CENTER);
        //Pongo el boton para cerrar
        JButton cerrar = new JButton("Cerrar");
        cerrar.addActionListener(e -> dispose()); 
        add(cerrar, BorderLayout.SOUTH);
    }
}
