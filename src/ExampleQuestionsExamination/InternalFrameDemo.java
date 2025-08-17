package ExampleQuestionsExamination;
import javax.swing.*;

public class InternalFrameDemo extends JFrame {
    public InternalFrameDemo() {
        setTitle("Internal Frame Demo");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JDesktopPane desktopPane = new JDesktopPane();
        add(desktopPane);

        JInternalFrame internalFrame = new JInternalFrame("Internal Frame", true, true, true, true);
        internalFrame.setSize(300, 200);
        internalFrame.setVisible(true);
        internalFrame.add(new JLabel("This is an internal frame inside the main frame"));

        desktopPane.add(internalFrame);
        internalFrame.setLocation(100, 100);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new InternalFrameDemo().setVisible(true);
            }
        });
    }
}