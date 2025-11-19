import java.awt.*;
import java.awt.geom.*;
import javax.swing.*; 

class BatWoman extends JComponent {
    public static void main(String[] args) { 
        int w = 1000;
        int h = 700;
        JFrame frame = new JFrame();
        frame.getContentPane().setBackground(Color.BLACK);
        frame.setSize(w, h);
        frame.setTitle("Batwoman by Rere"); 
        frame.add(new BatWoman()); 
        frame.setLocationRelativeTo(null);  
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }//end main method 

    protected void paintComponent(Graphics g) { 
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        //** String **//
        g2d.setColor(Color.GRAY);
        g2d.setFont(new Font("Chalkboard", Font.BOLD|Font.ITALIC, 20)); 
        g2d.drawString("Don't tell anyone!...", 30, 500);
        g2d.drawString("I'm Batwoman", 40, 530);
        //** Stars **//
        //** Star Num1 **//
        g2d.setColor(Color.YELLOW);
        g2d.drawLine(364, 44, 395, 79);
        g2d.drawLine(395, 44, 364, 79);
        g2d.drawLine(364, 62, 395, 62);
        //** Star Num2 **//
        g2d.drawLine(500, 79, 531, 114);
        g2d.drawLine(531, 79, 500, 114);
        g2d.drawLine(500, 97, 531, 97);
        //** Star Num3 **//
        g2d.drawLine(633, 43, 664, 78);
        g2d.drawLine(664, 43, 633, 79);
        g2d.drawLine(633, 61, 664, 61);
        //** Star Num4 **//
        g2d.drawLine(787, 97, 818, 132);
        g2d.drawLine(818, 98, 787, 132);
        g2d.drawLine(787, 115, 818, 115);
        //** Star Num5 **//
        g2d.drawLine(905, 41, 936, 76);
        g2d.drawLine(936, 41, 905, 76);
        g2d.drawLine(905, 60, 936, 60);
        //** Moon Light **//
        g2d.setColor(new Color(56, 241, 235,50));
        int[] xPoints3 = {0, 600, 1300};
        int[] yPoints3 = {0, 1000, 400};
        g2d.fillPolygon(xPoints3, yPoints3, 3);
        //** Moon **//
        g2d.setColor(new Color(17, 74, 110));
        g2d.fillOval(-30, -30, 175, 175);
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fillOval(50, 40, 15, 15);
        g2d.fillOval(100, 40, 15, 15);
        g2d.fillArc(60, 80, 40, 25, 0, -185);
        //** Black + Yellow Circles **//
        g2d.scale(0.6,0.6);
        g2d.translate(500, 400);
        g2d.setColor(Color.BLACK);
        g2d.fillOval(70, 55, 850, 550);
        g2d.setColor(new Color(0xf67989));
        g2d.fillOval(95, 80, 800, 500);
        //** Coverage Empty Space **//
        g2d.setColor(Color.BLACK);
        g2d.fillOval(200, 165, 625, 210);
        g2d.fillRect(384,135, 225, 250);
        g2d.fillRect(390, 360, 150, 50);
        g2d.fillRect(300, 320, 200, 50);
        g2d.fillRect(250, 320, 250, 50);
        g2d.fillRect(450, 380, 60, 80);
        g2d.fillRect(680, 320, 60, 80);
        //** Batwoman Curves **//
        g2d.setColor(new Color(0xf67989));
        CubicCurve2D.Double Cur2 = new CubicCurve2D.Double(296, 578, 211, 364, 366, 342, 388, 392);
        g2d.scale(0.75, 0.75);
        g2d.translate(50,100);
        g2d.fill(Cur2);
        CubicCurve2D.Double Cur3 =new CubicCurve2D.Double(388, 392, 418, 288, 577, 319, 573, 550);
        g2d.fill(Cur3);
        CubicCurve2D.Double Cur4 = new CubicCurve2D.Double(573, 550, 574, 314, 807, 278, 796, 392);
        g2d.fill(Cur4);
        CubicCurve2D.Double Cur5 = new CubicCurve2D.Double(796, 392, 860, 303, 1000, 359, 896, 578);
        g2d.fill(Cur5);
        CubicCurve2D.Double Cur7 = new CubicCurve2D.Double(930, 142, 927, 297, 730, 297, 758, 79);
        g2d.fill(Cur7);
        CubicCurve2D.Double Cur8 = new CubicCurve2D.Double(468,79, 463, 297, 286, 297, 296, 142);
        g2d.fill(Cur8);
        //** Batwoman Ears + Line Between Them **//
        g2d.setColor(Color.BLACK);
        g2d.drawLine(758, 79,468,79);
        int[] xPoints = {468, 525, 490};
        int[] yPoints = {82, 82, 30};
        g2d.fillPolygon(xPoints, yPoints, 3);
        int[] xPoints2 = {758, 701, 736};
        int[] yPoints2 = {82, 82, 30};
        g2d.fillPolygon(xPoints2, yPoints2, 3);
        //** Batwoman Wings **//
        CubicCurve2D.Double Cur6 = new CubicCurve2D.Double(896, 578, 1160, 480, 1150, 250, 930, 142);
        g2d.fill(Cur6);
        CubicCurve2D.Double Cur1 = new CubicCurve2D.Double(296, 142, 60, 215, 83, 474, 296, 578);
        g2d.fill(Cur1);
    }//end paintComponent method
}//end of Batwoman class