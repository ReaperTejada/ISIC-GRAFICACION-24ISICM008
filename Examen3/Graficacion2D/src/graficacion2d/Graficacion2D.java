
package graficacion2d;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;

public class Graficacion2D extends JPanel {
  @Override
  protected void paintComponent(Graphics g) {
      
      super.paintComponent(g);
      Graphics2D g2d = (Graphics2D) g;
      
      
      //Color de fondo
      g2d.setColor(new Color(0x0A192F));
      g2d.fillRect(0, 0, getWidth(), getHeight());
      
      //Rombo
      int[] xPuntos = {250, 320, 250, 180};
      int[] yPuntos = {100, 200, 300, 200};
      g2d.setColor(new Color(0, 255, 255)); 
      g2d.fillPolygon(xPuntos, yPuntos, 4);
      
      //Circulo
      g2d.setColor(Color.WHITE);
      g2d.setStroke(new BasicStroke(2));
      g2d.drawOval(130, 80, 240, 240);
      
      //cUADRADO
      g2d.setColor(Color.ORANGE);
      g2d.fillRect(40, 40, 40, 40);
      
      // CopiaTrasladada 300px en X y escalada a la mitad 
      AffineTransform original = g2d.getTransform();
      g2d.translate(300, 0);
      g2d.scale(0.5, 0.5);
        

      g2d.setColor(Color.GREEN);
      g2d.fillRect(80, 80, 40, 40);
      g2d.setTransform(original);
      
      //Etiqueta de la matrícula
      g2d.setColor(Color.YELLOW);
      g2d.setFont(new Font("Arial", Font.BOLD, 20));
      g2d.drawString("24ISICM008", 20, 480);
    }
      
      
    public static void main(String[] args) {
        JFrame ventana = new JFrame("Examen de graficacion");
        Graficacion2D lienzo = new Graficacion2D();
        ventana.add(lienzo);
        ventana.setSize(500, 520);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}





    
    

