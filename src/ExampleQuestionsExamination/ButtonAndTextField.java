package ExampleQuestionsExamination;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonAndTextField extends JFrame{
    JTextField txt1;
    JButton welcomeButton, clearButton;

    public ButtonAndTextField() {
        setTitle("Button and TextField example");
        setSize(200,300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new FlowLayout());
        txt1 = new JTextField(20);
        welcomeButton = new JButton("welcome");
        clearButton = new JButton("Clear");

        welcomeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txt1.setText("Welcome to Java Swing");
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txt1.setText("");
            }
        });

        add(txt1);
        add(welcomeButton);
        add(clearButton);
    }

    public static void main(String[] args) {
        new ButtonAndTextField().setVisible(true);
    }

}
