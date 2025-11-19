import java.awt.*;
import java.awt.geom.*;
import javax.swing.*; 

class Fish extends JComponent {
    public static void main(String[] args) { 
        int w = 600;
        int h = 560;
        JFrame frame = new JFrame();
        frame.getContentPane().setBackground(new Color(153, 204, 255));
        frame.setSize(w, h);
        frame.setTitle("Fish by Rere"); 
        frame.add(new Fish()); 
        frame.setLocationRelativeTo(null);  
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }//end main method 

    protected void paintComponent(Graphics g) { 
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(Color.BLUE);
        g2d.scale(0.75,0.75);
        g2d.translate(-55,-50);
        //Fish body
        g2d.draw(new CubicCurve2D.Double(639, 316, 266, 8, 483, 583, 165, 491)); //upper body 
        g2d.draw(new CubicCurve2D.Double(639, 316, 536, 548, 346, 255, 203, 296)); //lower body 
        g2d.draw(new CubicCurve2D.Double(165, 491, 483, 583, 346, 255, 203, 296)); //tail
        g2d.fillArc(620, 315, 20, 4,0,-180); //lips
        g2d.fillArc(550, 285, 30, 10,0,180); //eye
        //Bubbles
        g2d.drawOval(645, 310, 5, 5);
        g2d.drawOval(650, 305, 5, 5);
        g2d.drawOval(655, 300, 5, 5);
        //Algae
        g2d.setColor(new Color(0, 149, 67));
        g2d.fill(new CubicCurve2D.Double(216, 583, 144, 669, 300, 702, 212, 800));
        g2d.fill(new CubicCurve2D.Double(216, 583, 302, 665, 145, 703, 212, 800));
        g2d.fill(new CubicCurve2D.Double(416, 583, 344, 699, 500, 702, 412, 800));
        g2d.fill(new CubicCurve2D.Double(416, 583, 502, 699, 345, 703, 412, 800));
        g2d.fill(new CubicCurve2D.Double(616, 583, 544, 699, 700, 702, 612, 800));
        g2d.fill(new CubicCurve2D.Double(616, 583, 702, 699, 545, 703, 612, 800));
        g2d.fill(new CubicCurve2D.Double(216, 583, 144, 669, 300, 702, 212, 800));
        g2d.fill(new CubicCurve2D.Double(216, 583, 302, 665, 145, 703, 212, 800));
        g2d.fill(new CubicCurve2D.Double(416, 583, 344, 699, 500, 702, 412, 800));
        g2d.fill(new CubicCurve2D.Double(416, 583, 502, 699, 345, 703, 412, 800));
        g2d.fill(new CubicCurve2D.Double(616, 583, 544, 699, 700, 702, 612, 800));
        g2d.fill(new CubicCurve2D.Double(616, 583, 702, 699, 545, 703, 612, 800));
    }//end paintComponent method
}//end of Fish class
