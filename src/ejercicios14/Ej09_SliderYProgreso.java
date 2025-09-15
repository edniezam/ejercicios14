package ejercicios14;
import javax.swing.*;
import javax.swing.event.ChangeListener;
import java.awt.*;

public class Ej09_SliderYProgreso {
  public static void main(String[] args) {
    EventQueue.invokeLater(() -> {
      JFrame f = new JFrame("Ej09 - Slider & ProgressBar");
      f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      JPanel p = new JPanel(new BorderLayout(8,8));
      JSlider slider = new JSlider(0, 100, 50);
      JProgressBar bar = new JProgressBar(0, 100);
      bar.setValue(50);
      ChangeListener sync = e -> bar.setValue(slider.getValue());
      slider.addChangeListener(sync);
      p.add(slider, BorderLayout.NORTH);
      p.add(bar, BorderLayout.CENTER);
      f.add(p);
      f.setSize(360,160);
      f.setLocationRelativeTo(null);
      f.setVisible(true);
    });
  }
}
