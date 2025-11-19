import javax.swing.*;  
import java.awt.*;   
import java.awt.geom.*;  

public class Flowers extends JComponent {
    static int w = 750;
    static int h = 500; 

    public static void main(String[] args) { 
        JFrame frame = new JFrame();    
        Flowers canvas = new Flowers();  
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
        
        //Flower Dark Blue
        g2d.setTransform(originalTransform);
        g2d.translate(645, 60);
        drawFlower(g2d, 0, 0, 50, 30, 200);
        
        //Flower Medium Blue
        g2d.setTransform(originalTransform);
        g2d.translate(620, 80);
        g2d.rotate(Math.toRadians(35));
        drawFlower(g2d, 0, 0, 2, 136, 217);
        
        //Flower Dark Violet
        g2d.setTransform(originalTransform);
        g2d.translate(600, 120);
        g2d.rotate(Math.toRadians(105));
        drawFlower(g2d, 0, 0, 130, 0, 172);
       
        //Flower Medium Violet
        g2d.setTransform(originalTransform);
        g2d.translate(580, 170);
        g2d.rotate(Math.toRadians(125));
        drawFlower(g2d, 0, 0, 182, 16, 191);
       
        //Flower Light Violet
        g2d.setTransform(originalTransform);
        g2d.translate(570, 225);
        g2d.rotate(Math.toRadians(135));
        drawFlower(g2d, 0, 0, 204, 114, 245);
        
        //Flower Light Pink
        g2d.setTransform(originalTransform);
        g2d.translate(550, 270);
        g2d.rotate(Math.toRadians(135));
        drawFlower(g2d, 0, 0, 255, 150, 210);
        
        //Flower Medium Pink
        g2d.setTransform(originalTransform);
        g2d.translate(500, 300);
        g2d.rotate(Math.toRadians(145));
        drawFlower(g2d, 0, 0, 255, 105, 180);

        //Flower Dark Pink
        g2d.setTransform(originalTransform);
        g2d.translate(450, 310);
        g2d.rotate(Math.toRadians(155));
        drawFlower(g2d, 0, 0, 255, 0, 144);
        
        //Flower Darker Pink
        g2d.setTransform(originalTransform);
        g2d.translate(400, 310);
        g2d.rotate(Math.toRadians(165));
        drawFlower(g2d, 0, 0, 227, 11, 93);
       
        //Flower Dark Red
        g2d.setTransform(originalTransform);
        g2d.translate(350, 280);
        g2d.rotate(Math.toRadians(75));
        drawFlower(g2d, 0, 0, 234, 0, 52);
        
        //Flower Light Red
        g2d.setTransform(originalTransform);
        g2d.translate(310, 280);
        g2d.rotate(Math.toRadians(85));
        drawFlower(g2d, 0, 0, 255, 94, 94);
        
        //Flower Light Orange
        g2d.setTransform(originalTransform);
        g2d.translate(265, 280);
        g2d.rotate(Math.toRadians(95));
        drawFlower(g2d, 0, 0, 255, 130, 42);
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