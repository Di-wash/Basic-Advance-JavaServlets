package AdvanceJavaLabReport.Lab1;

import javax.swing.*;
import java.awt.event.*;

public class MouseKeyEvents {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Events Demo");
        JTextField textField = new JTextField();
        textField.setBounds(50, 50, 200, 30);

        textField.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                System.out.println("Key Pressed: " + e.getKeyChar());
            }
        });

        frame.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(frame, "Mouse Clicked at " + e.getX() + "," + e.getY());
            }
        });

        frame.add(textField);
        frame.setSize(300, 200);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}