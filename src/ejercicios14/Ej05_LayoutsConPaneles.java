package ejercicios14;
import javax.swing.*;
import java.awt.*;

public class Ej05_LayoutsConPaneles {
  private static JPanel formularioUsuario() {
    JPanel p = new JPanel(new FlowLayout());
    p.setBorder(BorderFactory.createTitledBorder("Usuario"));
    p.add(new JLabel("Nombre:")); p.add(new JTextField(10));
    p.add(new JLabel("Correo:")); p.add(new JTextField(12));
    p.add(new JButton("Guardar"));
    return p;
  }

  private static JPanel formularioProducto() {
    JPanel p = new JPanel(new FlowLayout());
    p.setBorder(BorderFactory.createTitledBorder("Producto"));
    p.add(new JLabel("Código:")); p.add(new JTextField(8));
    p.add(new JLabel("Precio:")); p.add(new JTextField(6));
    p.add(new JButton("Agregar"));
    return p;
  }

  public static void main(String[] args) {
    EventQueue.invokeLater(() -> {
      JFrame f = new JFrame("Ej05 - GridLayout con Paneles");
      f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      JPanel cont = new JPanel(new GridLayout(1,2,8,8));
      cont.add(formularioUsuario());
      cont.add(formularioProducto());
      f.add(cont);
      f.pack();
      f.setLocationRelativeTo(null);
      f.setVisible(true);
    });
  }
}
