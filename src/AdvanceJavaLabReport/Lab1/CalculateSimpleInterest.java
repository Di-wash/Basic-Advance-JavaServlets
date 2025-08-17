package AdvanceJavaLabReport.Lab1;
import javax.swing.*;

public class CalculateSimpleInterest{

    public static void main(String[] args) {
        JLabel p, r, t;
        JTextField txt1, txt2, txt3;

        JFrame frame = new JFrame("Calculate Simple Interest");
//        frame.setSize(500, 400);
        frame.setBounds(200,200, 300,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        p = new JLabel("enter principle: ");
        p.setBounds(300,200, 50,50);

        txt1 = new JTextField("Enter principle: ");
        txt1.setBounds(350, 200, 100,50);
        frame.add(txt1);
        frame.add(p);


        frame.setVisible(true);
    }

}
