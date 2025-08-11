import java.awt.*;

public class AWTExample {
    public AWTExample() {
        Frame f = new Frame("Sample UI With AWT");

        Label l = new Label("Hello Students", Label.CENTER);
        
        Label nameText = new Label("Enter your name : ");
        TextField nameField = new TextField(20);

        CheckboxGroup cbg = new CheckboxGroup();
        Checkbox enableBox = new Checkbox("Enable", cbg, true);
        Checkbox disableBox = new Checkbox("Disable", cbg, false);

        Choice courses = new Choice();
        List hobbies = new List(3, true); 
        Button btn = new Button("Click me");


        l.setBounds(50, 30, 200, 30);
        f.add(l);

        nameText.setBounds(50, 80, 120, 20);
        nameField.setBounds(180, 80, 150, 25);
        f.add(nameText);
        f.add(nameField);

        enableBox.setBounds(50, 120, 80, 20);
        disableBox.setBounds(140, 120, 80, 20);
        f.add(enableBox);
        f.add(disableBox);

        courses.setBounds(50, 160, 120, 25);
        courses.add("CSIT");
        courses.add("BIM");
        courses.add("BCA");
        f.add(courses);

        hobbies.setBounds(50, 200, 150, 70);
        hobbies.add("Chess");
        hobbies.add("Movies");
        hobbies.add("Music");
        f.add(hobbies);

        btn.setBounds(150, 300, 100, 30);  
        f.add(btn);

        f.setLayout(null);
        f.setSize(400, 400);
        f.setVisible(true);
    }

    public static void main(String[] args) {
        new AWTExample();
    }
}
