package AdvanceJavaLabReport.Lab1;
import javax.swing.*;
import java.awt.*;
public class DrawShapes extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.RED);
        g2d.drawRect(50, 50, 100, 60);
        g2d.setColor(Color.BLUE);
        g2d.drawOval(200, 50, 80, 80);
        g2d.setColor(Color.GREEN);
        int[] xPoints = {100, 150, 50};
        int[] yPoints = {200, 300, 300};
        g2d.drawPolygon(xPoints, yPoints, 3);
        // Fill an ellipse
        g2d.setColor(Color.MAGENTA);
        g2d.fillOval(250, 200, 100, 60);
    }
    public static void main(String[] args) {
        JFrame frame = new JFrame("2D Shape Drawing");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.add(new DrawShapes());
        frame.setVisible(true);
    }
}
