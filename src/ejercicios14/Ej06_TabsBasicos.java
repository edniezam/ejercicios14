package ejercicios14;
import javax.swing.*;
import java.awt.*;

public class Ej06_TabsBasicos {
  public static void main(String[] args) {
    EventQueue.invokeLater(() -> {
      JFrame f = new JFrame("Ej06 - JTabbedPane");
      f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      JTabbedPane tabs = new JTabbedPane();

      JPanel p1 = new JPanel();
      p1.add(new JLabel("Información personal"));

      JPanel p2 = new JPanel(new FlowLayout());
      p2.add(new JLabel("Mensaje:"));
      p2.add(new JTextField(12));
      p2.add(new JButton("Enviar"));

      JPanel p3 = new JPanel();
      p3.add(new JLabel("¡Gracias por usar la app!"));

      tabs.add("Perfil", p1);
      tabs.add("Contacto", p2);
      tabs.add("Gracias", p3);

      f.add(tabs);
      f.setSize(360,240);
      f.setLocationRelativeTo(null);
      f.setVisible(true);
    });
  }
}
