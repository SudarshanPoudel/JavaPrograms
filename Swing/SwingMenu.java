import javax.swing.*;
import java.awt.event.*;

public class SwingMenu extends JFrame
{
    public SwingMenu()
    {
        setTitle("Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setDefaultLookAndFeelDecorated(true);
        setSize(400, 400);

        JMenuBar mbar = new JMenuBar();
        JMenu file = new JMenu("File");
        file.setMnemonic('F');
        
        JMenuItem save = new JMenuItem("Save");
        save.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK));
        file.add(save);
        JMenuItem open = new JMenuItem("Open");
        open.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, ActionEvent.CTRL_MASK));
        file.add(open);
        JMenuItem disabled = new JMenuItem("Disabled");
        disabled.setEnabled(false);
        file.add(disabled);
        
        JMenu saveQuality = new JMenu("Save Quality");
        saveQuality.setToolTipText("High or Low Quality");
        JCheckBoxMenuItem useHigh = new JCheckBoxMenuItem("Use high quality");
        saveQuality.add(useHigh);
        file.add(saveQuality);
        
        mbar.add(file);
        setJMenuBar(mbar);
        setVisible(true);
    }

    public static void main(String[] args) {
        new SwingMenu();
    }
    
}
