import java.awt.*;
import java.awt.geom.*;
import javax.swing.*; 

class Leaf extends JComponent { 
    public static void main(String[] args) { 
        int w = 800;
        int h = 700;
        JFrame frame = new JFrame();
        frame.getContentPane().setBackground(new Color(0xc1e8ff));
        frame.setSize(w, h);
        frame.setTitle("Flower by Rere"); 
        frame.add(new Leaf()); 
        frame.setLocationRelativeTo(null);  
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }//end main method 

    protected void paintComponent(Graphics g) { 
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        //Ground
        g2d.setColor(new Color(0x1a946f));
        g2d.fillRect(0, 500, 800, 300);
        //SunLight
        g2d.setColor(new Color(231, 222, 167,100));
        int[] xPoints3 = {0, 600, 1300};
        int[] yPoints3 = {0, 1000, 400};
        g2d.fillPolygon(xPoints3, yPoints3, 3);
        //ButterFly 1
        g2d.setColor(new Color(0xc57f99));
        //Left Wing
        g2d.fill(new CubicCurve2D.Double(186, 444,192, 381,129, 379, 169, 461));
        g2d.fill(new CubicCurve2D.Double(169, 461,146, 418,135, 447, 169, 461));
        g2d.fill(new CubicCurve2D.Double(169, 461,86, 422,94, 504, 154, 480));
        g2d.setColor(Color.BLACK);
        g2d.draw(new CubicCurve2D.Double(186, 444,186, 393,144, 398, 169, 461));
        g2d.draw(new CubicCurve2D.Double(169, 461,149, 424,139, 450, 169, 461));
        g2d.draw(new CubicCurve2D.Double(169, 461,96, 428,102, 500, 154, 480));
        //Right Wing
        g2d.setColor(new Color(0xc57f99));
        g2d.fill(new CubicCurve2D.Double(186, 444,248, 425,253, 510, 169, 461));
        g2d.fill(new CubicCurve2D.Double(169, 461,205, 481,192, 509, 169, 461));
        g2d.fill(new CubicCurve2D.Double(169, 461,206, 549,145, 542, 154, 480));
        g2d.setColor(Color.BLACK);
        g2d.draw(new CubicCurve2D.Double(186, 444,234, 426,233, 497, 169, 461));
        g2d.draw(new CubicCurve2D.Double(169, 461,198, 477,187, 500, 169, 461));
        g2d.draw(new CubicCurve2D.Double(169, 461,196, 531,145, 528, 154, 480));;
        //Horns
        g2d.drawLine(191, 428, 185, 442);
        g2d.drawLine(196, 434, 186, 443);
        //Body
        g2d.fill(new CubicCurve2D.Double(153, 483,229, 428,162, 426, 153, 483));
        //ButterFly 2
        g2d.setColor(new Color(0x966fac));
        //Left Wing
        g2d.fill(new CubicCurve2D.Double(635, 137,593, 87,670, 50, 659, 142));
        g2d.fill(new CubicCurve2D.Double(659, 142,661, 106,693, 106, 659, 142));
        g2d.fill(new CubicCurve2D.Double(659, 142,724, 78,742, 137, 681, 152));
        g2d.setColor(Color.BLACK);
        g2d.draw(new CubicCurve2D.Double(635, 137,600, 98,666, 72, 659, 142));
        g2d.draw(new CubicCurve2D.Double(659, 142,660, 114,686, 115, 659, 142));
        g2d.draw(new CubicCurve2D.Double(659, 142,711, 94,730, 141, 681, 152));
        //Right Wing
        g2d.setColor(new Color(0x966fac));
        g2d.fill(new CubicCurve2D.Double(635, 137,575, 157,597, 215, 659, 142));
        g2d.fill(new CubicCurve2D.Double(659, 142,626, 184,658, 183, 659, 142));
        g2d.fill(new CubicCurve2D.Double(659, 142,653, 238,726, 199, 681, 152));
        g2d.setColor(Color.BLACK);
        g2d.draw(new CubicCurve2D.Double(635, 137,587, 151,610, 197, 659, 142));
        g2d.draw(new CubicCurve2D.Double(659, 142,633, 175,659, 175, 659, 142));
        g2d.draw(new CubicCurve2D.Double(659, 142,656, 215,719, 187, 681, 152));;
        //Horns
        g2d.drawLine(621, 131, 635, 137);
        g2d.drawLine(620, 138, 635, 137);
        //Body
        g2d.fill(new CubicCurve2D.Double(684, 153,597, 103,630, 166, 684, 153));
        //Sun
        g2d.setColor(new Color(255,205,0));
        g2d.fillOval(-30, -30, 175, 175);
        //Upper Leaf
        g2d.scale(0.5, 0.5);
        g2d.translate(650,600);
        g2d.setColor(new Color(0x1a946f));
        g2d.fill(new CubicCurve2D.Double(248, 375,312, 332,384, 369, 450, 400));
        g2d.setColor(Color.BLACK); 
        g2d.draw(new CubicCurve2D.Double(248, 375,312, 332,384, 369, 450, 400));
        //Bottom Leaf
        g2d.setColor(new Color(0x1a946f));
        g2d.fill(new CubicCurve2D.Double(248, 375,316, 456,406, 425, 450, 400));
        g2d.setColor(Color.BLACK); 
        g2d.draw(new CubicCurve2D.Double(248, 375,316, 456,406, 425, 450, 400));
        //Center Line
        g2d.setStroke(new BasicStroke(3));
        g2d.setColor(new Color(0x1a946f));                       
        g2d.draw(new CubicCurve2D.Double(235, 372,317, 400, 393, 377,450, 400));             
        g2d.draw(new CubicCurve2D.Double(255, 206,250, 354, 207, 378,267, 536));
        //Flower  
        g2d.setColor(Color.PINK);
        g2d.fillOval(190, 110, 80, 80);
        g2d.fillOval(240, 110, 80, 80);
        g2d.fillOval(240,150, 80, 80);
        g2d.fillOval(190, 150, 80, 80);
        //Flower Center
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(218, 132, 75, 75);
    }//end paintComponent method
}///end Leaf class