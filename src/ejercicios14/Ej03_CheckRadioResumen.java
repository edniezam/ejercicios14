package ejercicios14;
import javax.swing.*;
import java.awt.*;

public class Ej03_CheckRadioResumen {
  public static void main(String[] args) {
    EventQueue.invokeLater(() -> {
      JFrame f = new JFrame("Ej03 - Check & Radio");
      f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      JPanel p = new JPanel();
      p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));

      JCheckBox chkTerminos = new JCheckBox("Acepto términos");
      JCheckBox chkNoticias = new JCheckBox("Deseo recibir noticias");

      JPanel genero = new JPanel(new FlowLayout(FlowLayout.LEFT));
      JRadioButton rM = new JRadioButton("Masculino");
      JRadioButton rF = new JRadioButton("Femenino");
      ButtonGroup g = new ButtonGroup();
      g.add(rM); g.add(rF);
      genero.add(new JLabel("Género:"));
      genero.add(rM); genero.add(rF);

      JButton enviar = new JButton("Enviar");
      enviar.addActionListener(e -> {
        String gen = rM.isSelected() ? "Masculino" : (rF.isSelected() ? "Femenino" : "No seleccionado");
        String msg = String.format("Términos: %s%nNoticias: %s%nGénero: %s",
          chkTerminos.isSelected(), chkNoticias.isSelected(), gen);
        JOptionPane.showMessageDialog(f, msg);
      });

      p.add(chkTerminos);
      p.add(chkNoticias);
      p.add(genero);
      p.add(enviar);
      f.add(p);
      f.pack();
      f.setLocationRelativeTo(null);
      f.setVisible(true);
    });
  }
}
