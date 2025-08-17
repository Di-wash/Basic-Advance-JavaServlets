package AdvanceJavaLabReport.Lab1;
import javax.swing.*;
import java.awt.*;
public class LayoutDemo {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Layout Demo");
        JPanel panel1 = new JPanel(new FlowLayout());
        panel1.add(new JButton("Button 1"));
        panel1.add(new JButton("Button 2"));

        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.add(new JButton("North"), BorderLayout.NORTH);
        panel2.add(new JButton("South"), BorderLayout.SOUTH);
        panel2.add(new JButton("Center"), BorderLayout.CENTER);

        JPanel panel3 = new JPanel(new GridLayout(2, 2));
        panel3.add(new JButton("1"));
        panel3.add(new JButton("2"));
        panel3.add(new JButton("3"));
        panel3.add(new JButton("4"));

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.add("FlowLayout", panel1);
        tabbedPane.add("BorderLayout", panel2);
        tabbedPane.add("GridLayout", panel3);

        frame.add(tabbedPane);
        frame.setSize(400, 300);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}