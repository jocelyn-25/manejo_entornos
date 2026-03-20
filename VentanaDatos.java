import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;

public class VentanaDatos extends JFrame {

    public VentanaDatos() {
        setTitle("Datos del Alumno");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        add(new PanelDatos());

        setVisible(true);
    }

    // Panel donde se dibuja el texto
    class PanelDatos extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            g.drawString("Nombre Alumno: Jocelyn Lara Jimenez", 20, 40);
            g.drawString("Grupo: 25A", 20, 70);
            g.drawString("Turno: Matutino", 20, 100);
            g.drawString("Año de ejecución: 2026", 20, 130);
        }
    }

    public static void main(String[] args) {
        new VentanaDatos();
    }
}
