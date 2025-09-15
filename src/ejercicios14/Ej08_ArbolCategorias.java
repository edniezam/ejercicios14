package ejercicios14;
import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.*;

public class Ej08_ArbolCategorias {
  public static void main(String[] args) {
    EventQueue.invokeLater(() -> {
      JFrame f = new JFrame("Ej08 - JTree");
      f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

      DefaultMutableTreeNode root = new DefaultMutableTreeNode("Categorías");
      DefaultMutableTreeNode electronica = new DefaultMutableTreeNode("Electrónica");
      electronica.add(new DefaultMutableTreeNode("Celulares"));
      electronica.add(new DefaultMutableTreeNode("Laptops"));
      DefaultMutableTreeNode ropa = new DefaultMutableTreeNode("Ropa");
      ropa.add(new DefaultMutableTreeNode("Hombre"));
      ropa.add(new DefaultMutableTreeNode("Mujer"));
      root.add(electronica);
      root.add(ropa);

      JTree tree = new JTree(root);
      f.add(new JScrollPane(tree));
      f.setSize(300,300);
      f.setLocationRelativeTo(null);
      f.setVisible(true);
    });
  }
}
