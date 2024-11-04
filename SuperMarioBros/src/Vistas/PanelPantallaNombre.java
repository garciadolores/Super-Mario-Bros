package Vistas;

import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class PanelPantallaNombre extends JPanel{
    protected String nombreJugador;
    protected ControladorVistas i;
    private Image imagenFondo;

    public PanelPantallaNombre(ControladorDeVistas controladorVistas){
        // ... inicialización de atributos y componentes ...
        controladorVistas = controladorVistas; // Si necesitas guardar el controlador

        setPreferredSize(new Dimension(300, 200));

        // Carga la imagen
        imagenFondo = new ImageIcon(getClass().getResource("/ImagenesVentanas/botonRanking.png")).getImage();
        setLayout(new FlowLayout());  // Ajusta el layout según tus necesidades

        // Añade los componentes que necesites
        JTextField campoNombre = new JTextField(20);
        this.add(campoNombre);

    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(imagenFondo, 0, 0, getWidth(), getHeight(), this);
    }

    public void PedirElNombre(){
        // Crear el JDialog como modal
        JDialog dialog = new JDialog((JFrame) null, "Ingresa su Nombre", true);
        dialog.setSize(300, 150);
        dialog.setLocationRelativeTo(null);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        
        // Crear un JPanel para organizar los componentes
        JPanel panel = new JPanel();
        //panel.add(this);

        JLabel label = new JLabel("Nombre:");
        JTextField campoNombre = new JTextField(15);
        JButton btnAceptar = new JButton("Aceptar");
        
        // Acción del botón Aceptar
        btnAceptar.addActionListener(e -> {
            nombreJugador = campoNombre.getText();
            dialog.dispose();  // Cierra el diálogo
        });
        
        // Agregar los componentes al panel y luego al JDialog
        panel.add(label);
        panel.add(campoNombre);
        panel.add(btnAceptar);
        dialog.add(panel);
        
        dialog.setVisible(true);  // Mostrar el diálogo
        this.repaint();
        
        System.out.println("El nombre es: " + nombreJugador);
    }

    public String getNombreJugador() {
        return nombreJugador;
    }

}
