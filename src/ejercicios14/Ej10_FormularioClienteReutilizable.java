package ejercicios14;
import javax.swing.*;
import java.awt.*;

class FormularioCliente extends JPanel {
  JTextField tfCedula = new JTextField(10);
  JTextField tfNombre = new JTextField(12);
  JTextField tfCorreo = new JTextField(14);

  FormularioCliente() {
    setBorder(BorderFactory.createTitledBorder("Cliente"));
    setLayout(new GridBagLayout());
    GridBagConstraints c = new GridBagConstraints();
    c.insets = new Insets(4,4,4,4);
    c.gridx=0; c.gridy=0; add(new JLabel("Cédula:"), c);
    c.gridx=1; add(tfCedula, c);
    c.gridx=0; c.gridy=1; add(new JLabel("Nombre:"), c);
    c.gridx=1; add(tfNombre, c);
    c.gridx=0; c.gridy=2; add(new JLabel("Correo:"), c);
    c.gridx=1; add(tfCorreo, c);
  }
}

public class Ej10_FormularioClienteReutilizable {
  private static JFrame crearVentana(String titulo) {
    JFrame f = new JFrame(titulo);
    f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    f.add(new FormularioCliente());
    f.pack();
    f.setLocationRelativeTo(null);
    return f;
  }

  public static void main(String[] args) {
    EventQueue.invokeLater(() -> {
      JFrame a = crearVentana("Cliente - Ventana A");
      JFrame b = crearVentana("Cliente - Ventana B");
      a.setVisible(true);
      b.setVisible(true);
    });
  }
}
