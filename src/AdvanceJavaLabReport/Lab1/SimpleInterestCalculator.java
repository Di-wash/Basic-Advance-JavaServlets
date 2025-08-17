package AdvanceJavaLabReport.Lab1;

import javax.swing.*;
import java.awt.event.*;

public class SimpleInterestCalculator {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple Interest Calculator");
        JLabel l1 = new JLabel("Principal:");
        JLabel l2 = new JLabel("Rate:");
        JLabel l3 = new JLabel("Time:");
        JLabel l4 = new JLabel("Interest:");
        JTextField tf1 = new JTextField();
        JTextField tf2 = new JTextField();
        JTextField tf3 = new JTextField();
        JTextField tf4 = new JTextField();
        tf4.setEditable(false);
        JButton btn = new JButton("Calculate");

        l1.setBounds(30, 30, 80, 25);
        tf1.setBounds(120, 30, 100, 25);
        l2.setBounds(30, 70, 80, 25);
        tf2.setBounds(120, 70, 100, 25);
        l3.setBounds(30, 110, 80, 25);
        tf3.setBounds(120, 110, 100, 25);
        btn.setBounds(70, 150, 100, 30);
        l4.setBounds(30, 190, 80, 25);
        tf4.setBounds(120, 190, 100, 25);

        btn.addActionListener(e -> {
            double p = Double.parseDouble(tf1.getText());
            double r = Double.parseDouble(tf2.getText());
            double t = Double.parseDouble(tf3.getText());
            double interest = (p * r * t) / 100;
            tf4.setText(String.valueOf(interest));
        });

        frame.add(l1); frame.add(tf1);
        frame.add(l2); frame.add(tf2);
        frame.add(l3); frame.add(tf3);
        frame.add(btn);
        frame.add(l4); frame.add(tf4);

        frame.setSize(300, 300);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}