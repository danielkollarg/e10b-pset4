/*
 * This class creates a graphical traffic light. It contains a main function
 * to start the application and create the traffic light.
 * 
 * @author Daniel Kollar-Gasiewski
 */
import java.awt.Color;
import java.awt.Graphics;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class TrafficLight {
    
    public static void main(String[] args) {
        JFrame lightFrame = new JFrame("Traffic Light");
        lightFrame.add(new CreateTrafficLight());
        lightFrame.setSize(300, 600);
        lightFrame.setDefaultCloseOperation (JFrame.EXIT_ON_CLOSE);
        lightFrame.setVisible(true);
    }
}

class CreateTrafficLight extends JPanel {

    public void paintComponent (Graphics g) {
        super.paintComponent(g);

        // radius, x position, height do not change per light
        int radius = getHeight() / 6;
        int height = getHeight() / 3;

        // red light
        Color color = Color.RED;
        g.setColor(color);
        g.fillOval(0, 0, getWidth(), height);

        // yellow light
        color = Color.YELLOW.darker();
        g.setColor(color);
        g.fillOval(0, radius * 2, getWidth(), height);

        color = Color.GREEN.darker();
        g.setColor(color);
        g.fillOval(0, radius * 4, getWidth(), height);
    }
}