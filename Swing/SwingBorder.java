import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class SwingBorder extends JFrame
{
    public SwingBorder()
    {
        JPanel p1 = new JPanel();
        p1.add(new JLabel("Bevel Border"));
        p1.setBorder(BorderFactory.createRaisedBevelBorder());
        
        JPanel p2 = new JPanel();
        p2.add(new JLabel("Line Border"));
        p2.setBorder(BorderFactory.createLineBorder(Color.RED, 10, true));
        
        JPanel p3 = new JPanel();
        p3.add(new JLabel("Matte Border"));
        p3.setBorder(BorderFactory.createMatteBorder(2, 2, 12, 12, Color.GRAY));

        JPanel p4 = new JPanel();
        p4.add(new JLabel("Compound Border"));
        p4.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEtchedBorder(EtchedBorder.RAISED, Color.BLUE, Color.GREEN),
            BorderFactory.createMatteBorder(3, 3, 3, 3, Color.RED)
        ));
        

        add(p1);
        add(p2);
        add(p3);
        add(p4);
        setTitle("Swing borders");
        setDefaultLookAndFeelDecorated(true);
        setLayout(new GridLayout(2, 2, 20, 20));
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new SwingBorder();
    }
}
