package AdvanceJavaLabReport.Lab1;
import javax.swing.*;
public class NestedMenuExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Menu Example");
        JMenuBar menuBar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenu edit = new JMenu("Edit");

        JMenu newMenu = new JMenu("New");
        JMenuItem project = new JMenuItem("Project");
        JMenuItem fileItem = new JMenuItem("File");
        newMenu.add(project);
        newMenu.add(fileItem);

        JMenuItem open = new JMenuItem("Open");
        JMenuItem save = new JMenuItem("Save");
        file.add(newMenu);
        file.add(open);
        file.add(save);

        JMenuItem copy = new JMenuItem("Copy");
        JMenuItem paste = new JMenuItem("Paste");
        edit.add(copy);
        edit.add(paste);
        menuBar.add(file);
        menuBar.add(edit);
        frame.setJMenuBar(menuBar);
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}