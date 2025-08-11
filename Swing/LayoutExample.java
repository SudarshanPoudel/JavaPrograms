import java.awt.*;

public class LayoutExample {
    public LayoutExample(String layoutType) {
        Frame f = new Frame();
        f.setSize(400, 300);
        f.setTitle(layoutType);
        f.setLayout(null); // default before setting actual layout

        Button b1 = new Button("Button 1");
        Button b2 = new Button("Button 2");
        Button b3 = new Button("Button 3");
        Button b4 = new Button("Button 4");
        Button b5 = new Button("Button 5");

        if (layoutType.equals("Flow Layout")) {
            f.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 20));
            f.add(b1);
            f.add(b2);
            f.add(b3);
            f.add(b4);
            f.add(b5);
        } 
        else if (layoutType.equals("Border Layout")) {
            f.setLayout(new BorderLayout(20, 20));
            f.add(b1, BorderLayout.EAST);
            f.add(b2, BorderLayout.WEST);
            f.add(b3, BorderLayout.NORTH);
            f.add(b4, BorderLayout.SOUTH);
            f.add(b5, BorderLayout.CENTER);
        } 
        else if (layoutType.equals("Grid Layout")) {
            f.setLayout(new GridLayout(0, 3, 20, 20));
            f.add(b1);
            f.add(b2);
            f.add(b3);
            f.add(b4);
            f.add(b5);
        } 
        else if (layoutType.equals("Grid Bag Layout")) {
            f.setLayout(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();

            // Button 1 at (0,0)
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.fill = GridBagConstraints.HORIZONTAL;
            gbc.insets = new Insets(5, 5, 5, 5);
            f.add(b1, gbc);

            // Button 2 at (1,0)
            gbc.gridx = 1;
            f.add(b2, gbc);

            // Button 3 at (2,0)
            gbc.gridx = 2;
            f.add(b3, gbc);

            // Button 4 at (0,1), spans 2 columns
            gbc.gridx = 0;
            gbc.gridy = 1;
            gbc.gridwidth = 3;
            f.add(b4, gbc);

            // Button 5 at (2,1)
            gbc.gridx = 3;
            gbc.gridy = 0;
            gbc.gridheight = 2;
            gbc.gridwidth = 1;
            gbc.fill = GridBagConstraints.VERTICAL;
            f.add(b5, gbc);
        }

        f.setVisible(true);
    }

    public static void main(String[] args) {
        new LayoutExample("Flow Layout");
        new LayoutExample("Border Layout");
        new LayoutExample("Grid Layout");
        new LayoutExample("Grid Bag Layout");
    }
}
