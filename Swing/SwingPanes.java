import java.awt.*;
import javax.swing.*;

public class SwingPanes extends JFrame
{
    public SwingPanes(String paneType)
    {
        setTitle(paneType);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setDefaultLookAndFeelDecorated(true);
        setSize(400, 400);

        if (paneType.equals("Desktop Pane"))
        {
            JDesktopPane dp = new JDesktopPane();
            JInternalFrame iframe = new JInternalFrame("Internal", true, true, true, true);
            iframe.setSize(200, 200);
            iframe.setLocation(100, 100);
            iframe.setBackground(Color.RED);
            iframe.setVisible(true);
            dp.add(iframe);
            add(dp);
        }

        else if(paneType.equals("Split Pane"))
        {
            JTextArea leftArea = new JTextArea("Left Panel");
            JTextArea rightArea = new JTextArea("Right Panel");
            JSplitPane sp = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT, 
                new JScrollPane(leftArea),
                new JScrollPane(rightArea)
            );
            add(sp);
        }

        else if(paneType.equals("Tabbed Pane"))
        {
            JTabbedPane jp = new JTabbedPane();
            JPanel leftPanel = new JPanel();
            JPanel rightPanel = new JPanel();
            leftPanel.setBackground(Color.RED);
            rightPanel.setBackground(Color.BLUE);
            jp.addTab("Red", leftPanel);
            jp.addTab("Blue", rightPanel);
            add(jp);
        }


        setVisible(true);

    }
    
    public static void main(String[] args) {
        new SwingPanes("Desktop Pane");
        new SwingPanes("Split Pane");
        new SwingPanes("Tabbed Pane");
    }
}
