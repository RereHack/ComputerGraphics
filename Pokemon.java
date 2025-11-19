import java.awt.*;
import javax.swing.*;
public class Pokemon extends JComponent{
    public static void main(String[] args){
        int w = 650;
        int h = 460;
        JFrame frame = new JFrame();
        Pokemon canvas = new Pokemon();
        frame.getContentPane().setBackground(Color.WHITE);
        frame.setSize(w,h);
        frame.setTitle("Drawing by Rere");
        frame.add(canvas);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }//End main method
    protected void paintComponent(Graphics g){
        Graphics2D g2d = (Graphics2D) g;
        
        g2d.setColor(Color.RED);
        g2d.fillArc(100, 100, 150,150, 0, 180);

        g2d.setColor(new Color(200,200,200));
        g2d.fillArc(100, 100, 150,150, 0, -180);

        g2d.setColor(Color.WHITE);
        g2d.fillArc(130, 110, 125,125, 0, -180);

        g2d.setColor(Color.GRAY);
        g2d.fillRoundRect(100, 160, 150, 19,15,15);
        g2d.fillOval(170, 147, 40, 40);
        
        g2d.setColor(Color.WHITE);
        g2d.fillOval(177, 154, 27, 27);

        g2d.setColor(Color.GRAY);
        g2d.drawOval(181, 158, 20, 20);
        
        g2d.setColor(Color.WHITE);
        g2d.fillOval(125, 112, 30, 20);
    }//End paintComponent method
}//End Pokemon class