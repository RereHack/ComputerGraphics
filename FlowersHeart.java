import javax.swing.*;  
import java.awt.*;   
import java.awt.geom.*;  

public class FlowersHeart extends JComponent {
    static int w = 750;
    static int h = 500; 

    public static void main(String[] args) { 
        JFrame frame = new JFrame();    
        FlowersHeart canvas = new FlowersHeart();  
        frame.getContentPane().setBackground(new Color(191,209,229)); 
        frame.setSize(w, h);      
        frame.setTitle("Flowers by Rere :)");  
        frame.add(canvas);      
        frame.setLocationRelativeTo(null);   
        frame.setVisible(true);    
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   
    }

    @Override
    protected void paintComponent(Graphics g) { 
        Graphics2D g2d = (Graphics2D) g; 
        
        AffineTransform originalTransform = g2d.getTransform();
        
        //Flower 1 - Dark blue
        drawFlower(g2d, 385, 110, 50, 30, 200);
        
        //Flower 2 - Medium Blue
         g2d.setTransform(originalTransform);
         g2d.translate(445, 105);
         g2d.rotate(Math.toRadians(35));
         drawFlower(g2d, 0, 0, 2, 136, 217);
        
        //Flower 3 - Light Blue
         g2d.setTransform(originalTransform);
         g2d.translate(480, 140);
         g2d.rotate(Math.toRadians(45));
         drawFlower(g2d, 0, 0, 153, 204, 255);
        
        //Flower 4 - Dark Green
        g2d.setTransform(originalTransform);
        g2d.translate(490, 200);
        g2d.rotate(Math.toRadians(55));
        drawFlower(g2d, 0, 0, 0, 149, 67);
        
        //Flower 5 - Medium Green
        g2d.setTransform(originalTransform);
        g2d.translate(480, 240);
        g2d.rotate(Math.toRadians(65));
        drawFlower(g2d, 0, 0, 0, 200, 58);
        
        //Flower 6 - Dark Red
        g2d.setTransform(originalTransform);
        g2d.translate(460, 270);
        g2d.rotate(Math.toRadians(75));
        drawFlower(g2d, 0, 0, 234, 0, 52);
        
        //Flower 7 - Light Red
        g2d.setTransform(originalTransform);
        g2d.translate(420, 290);
        g2d.rotate(Math.toRadians(85));
        drawFlower(g2d, 0, 0, 255, 94, 94);
        
        //Flower 8 - Light Orange
        g2d.setTransform(originalTransform);
        g2d.translate(390, 300);
        g2d.rotate(Math.toRadians(95));
        drawFlower(g2d, 0, 0, 255, 130, 42);

        //Flower 9 - Dark Orange
        g2d.setTransform(originalTransform);
        g2d.translate(350, 315);
        g2d.rotate(Math.toRadians(175));
        drawFlower(g2d, 0, 0, 237, 145, 33);

        //Flower 10 - Darker Pink
        g2d.setTransform(originalTransform);
        g2d.translate(325, 300);
        g2d.rotate(Math.toRadians(165));
        drawFlower(g2d, 0, 0, 227, 11, 93);

        //Flower 11 - Dark Pink
        g2d.setTransform(originalTransform);
        g2d.translate(300, 260);
        g2d.rotate(Math.toRadians(155));
        drawFlower(g2d, 0, 0, 255, 0, 144);

        //Flower 12 - Medium Pink
        g2d.setTransform(originalTransform);
        g2d.translate(285, 220);
        g2d.rotate(Math.toRadians(145));
        drawFlower(g2d, 0, 0, 255, 105, 180);

        //Flower 13 - Light Pink
        g2d.setTransform(originalTransform);
        g2d.translate(280, 165);
        g2d.rotate(Math.toRadians(135));
        drawFlower(g2d, 0, 0, 255, 150, 210);

        //Flower 14 - Light Violet
        g2d.setTransform(originalTransform);
        g2d.translate(305, 130);
        g2d.rotate(Math.toRadians(135));
        drawFlower(g2d, 0, 0, 204, 114, 245);

        //Flower 15 - Medium Violet
        g2d.setTransform(originalTransform);
        g2d.translate(340, 120);
        g2d.rotate(Math.toRadians(125));
        drawFlower(g2d, 0, 0, 182, 16, 191);

        //Flower 16 - Dark Violet
        g2d.setTransform(originalTransform);
        g2d.translate(375, 130);
        g2d.rotate(Math.toRadians(105));
        drawFlower(g2d, 0, 0, 130, 0, 172);
        
        g2d.setTransform(originalTransform);
    }

    private void drawFlower(Graphics2D g2d, int x, int y, int r, int g, int b) {
        // Draw Petals
        g2d.setColor(new Color(r, g, b));
        g2d.fillOval(x - 15, y - 12, 30, 30); //Top - Left
        g2d.fillOval(x + 15, y - 12, 30, 30); //Top - Right
        g2d.fillOval(x - 15, y + 15, 30, 30); //Bottom - Left
        g2d.fillOval(x + 15, y + 15, 30, 30); //Bottom - Right

        // Draw Flower Center
        g2d.setColor(new Color(255,240,0));
        g2d.fillOval(x, y, 30, 30);  // Center
    }
}
