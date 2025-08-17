package AdvanceJavaLabReport.Lab1;

import javax.swing.*;
import java.awt.event.*;

public class AdapterExample extends MouseAdapter {
    JFrame frame;

    AdapterExample() {
        frame = new JFrame("Adapter Example");
        JButton btn = new JButton("Click Anywhere");
        btn.setBounds(50, 50, 150, 30);
        frame.add(btn);
        frame.addMouseListener(this);
        frame.setSize(300, 200);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void mouseClicked(MouseEvent e) {
        JOptionPane.showMessageDialog(frame, "Mouse clicked using adapter!");
    }

    public static void main(String[] args) {
        new AdapterExample();
    }
}