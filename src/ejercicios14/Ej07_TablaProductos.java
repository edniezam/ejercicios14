package ejercicios14;
import javax.swing.*;
import java.awt.*;

public class Ej07_TablaProductos {
  public static void main(String[] args) {
    EventQueue.invokeLater(() -> {
      JFrame f = new JFrame("Ej07 - JTable con Scroll");
      f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      String[] cols = {"Código","Nombre","Precio"};
      Object[][] rows = {
        {"P01","Café",2.50},
        {"P02","Pan",1.00},
        {"P03","Queso",3.80}
      };
      JTable table = new JTable(rows, cols);
      JScrollPane sp = new JScrollPane(table);
      f.add(sp);
      f.setSize(400,220);
      f.setLocationRelativeTo(null);
      f.setVisible(true);
    });
  }
}
