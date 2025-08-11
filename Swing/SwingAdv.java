import javax.swing.*;
import javax.swing.tree.*;

import java.awt.*;

public class SwingAdv extends JFrame
{
    public SwingAdv()
    {
        setTitle("Swing Tree, Table and Progressbar");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setDefaultLookAndFeelDecorated(true);
        setSize(800, 400);
        setLayout(new FlowLayout());

        DefaultMutableTreeNode food = new DefaultMutableTreeNode("Foods");
        DefaultMutableTreeNode nonVeg = new DefaultMutableTreeNode("Veg");
        DefaultMutableTreeNode veg = new DefaultMutableTreeNode("Nonveg");
        food.add(nonVeg);
        food.add(veg);

        JTree tree = new JTree(food);
        add(tree);

        String[] cn = {"S.N", "Title", "Artist"};
        String[][] data = {{"1", "Book 1", "Sudarshan"}, {"2", "Book 2", "Shyam"}};
        JTable table = new JTable(data, cn);
        add(table);

        JProgressBar pb = new JProgressBar(0, 100);
        pb.setValue(25);
        add(pb);

        setVisible(true);
    }

    public static void main(String[] args) {
        new SwingAdv();
    }
}
