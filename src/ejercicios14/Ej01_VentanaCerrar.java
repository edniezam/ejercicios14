package ejercicios14;
import javax.swing.*;
import java.awt.EventQueue;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;

public class Ej01_VentanaCerrar {
  public static void main(String[] args) {
    EventQueue.invokeLater(() -> {
      JFrame f = new JFrame("Ej01 - Ventana con Cerrar");
      f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      JLabel lbl = new JLabel("Estudiante: Tu Nombre Aquí", SwingConstants.CENTER);
      JButton cerrar = new JButton("Cerrar");
      cerrar.addActionListener(e -> f.dispose());
      f.add(lbl, BorderLayout.CENTER);
      f.add(cerrar, BorderLayout.SOUTH);
      f.setSize(360, 180);
      f.setLocationRelativeTo(null);
      f.setVisible(true);
    });
  }
}
