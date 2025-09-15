package ejercicios14;
import javax.swing.*;
import java.awt.*;

public class Ej04_ComboYLista {
  public static void main(String[] args) {
    EventQueue.invokeLater(() -> {
      JFrame f = new JFrame("Ej04 - Combo y Lista");
      f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      String[] ciudades = {"Quito","Guayaquil","Cuenca","Loja","Ambato"};
      String[] frutas = {"Manzana","Banano","Naranja","Pera","Uva","Piña"};

      JPanel p = new JPanel(new BorderLayout(8,8));
      JPanel norte = new JPanel(new FlowLayout());
      JComboBox<String> combo = new JComboBox<>(ciudades);
      norte.add(new JLabel("Ciudad:"));
      norte.add(combo);
      p.add(norte, BorderLayout.NORTH);

      JList<String> list = new JList<>(frutas);
      list.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
      p.add(new JScrollPane(list), BorderLayout.CENTER);

      JButton mostrar = new JButton("Mostrar Selecciones");
      mostrar.addActionListener(e -> {
        String ciudad = (String) combo.getSelectedItem();
        java.util.List<String> sel = list.getSelectedValuesList();
        JOptionPane.showMessageDialog(f, "Ciudad: " + ciudad + "\nFrutas: " + sel);
      });
      p.add(mostrar, BorderLayout.SOUTH);

      f.add(p);
      f.setSize(420, 300);
      f.setLocationRelativeTo(null);
      f.setVisible(true);
    });
  }
}
