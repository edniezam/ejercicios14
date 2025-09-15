package ejercicios14;
import javax.swing.*;
import java.awt.*;

public class Ej02_EdadValidator {
  public static void main(String[] args) {
    EventQueue.invokeLater(() -> {
      JFrame f = new JFrame("Ej02 - Validar Edad");
      f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      JPanel p = new JPanel(new FlowLayout());
      p.add(new JLabel("Edad:"));
      JTextField tf = new JTextField(5);
      p.add(tf);
      JButton validar = new JButton("Validar");
      validar.addActionListener(e -> {
        try {
          int edad = Integer.parseInt(tf.getText().trim());
          String msg = (edad >= 18) ? "Mayor de edad" : "Menor de edad";
          JOptionPane.showMessageDialog(f, msg);
        } catch (NumberFormatException ex) {
          JOptionPane.showMessageDialog(f, "Ingresa un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        }
      });
      p.add(validar);
      f.add(p);
      f.pack();
      f.setLocationRelativeTo(null);
      f.setVisible(true);
    });
  }
}
