import javax.swing.*;
import java.awt.*;

public class SwingChoosers  extends JFrame
{
    public SwingChoosers()
    {
        setTitle("Choosers");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setDefaultLookAndFeelDecorated(true);
        setSize(400, 400);
        
        JPanel p = new JPanel();
        add(p);

        JFileChooser fc = new JFileChooser();
        fc.showOpenDialog(this);

        Color c = JColorChooser.showDialog(this, "Pick one Color", Color.WHITE);
        p.setBackground(c);
        setVisible(true);
    }

    public static void main(String[] args) {
        new SwingChoosers();
    }
    
}
