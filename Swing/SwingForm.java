import javax.swing.*;
import java.awt.*;

public class SwingForm extends JFrame
{
    public SwingForm()
    {
        JPanel p = new JPanel(new GridLayout(0, 1)); 

        JPanel uidRow = new JPanel(new FlowLayout());
        JLabel uidLabel = new JLabel("Enter your uid ");
        uidRow.add(uidLabel);
        JTextField uid = new JTextField(20);
        uidRow.add(uid);
        p.add(uidRow);


        JPanel passRow = new JPanel(new FlowLayout());
        JLabel passLabel = new JLabel("Enter your password: ");
        passRow.add(passLabel);
        JPasswordField pass = new JPasswordField(20);
        passRow.add(pass);
        p.add(passRow);

        JPanel hobbiesRow = new JPanel(new FlowLayout());
        JLabel hobbiesLabel = new JLabel("Select your Hobbies");
        hobbiesRow.add(hobbiesLabel);
        JCheckBox music = new JCheckBox("Music");
        hobbiesRow.add(music);
        JCheckBox chess = new JCheckBox("Chess");
        hobbiesRow.add(chess);
        JCheckBox reading = new JCheckBox("Reading");
        hobbiesRow.add(reading);
        p.add(hobbiesRow);

        JPanel genderRow = new JPanel(new FlowLayout());
        JLabel genderLabel = new JLabel("Select gender");
        genderRow.add(genderLabel);
        ButtonGroup bg = new ButtonGroup();
        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");
        bg.add(male);
        bg.add(female);
        genderRow.add(male);
        genderRow.add(female);
        p.add(genderRow);

        JPanel courseRow = new JPanel(new FlowLayout());
        JLabel courseLabel = new JLabel("Select Your Course");
        courseRow.add(courseLabel);
        String[] courseList = {"BCA", "CSIT", "BIM", "BIT"};
        JComboBox<String> courses = new JComboBox<>(courseList);
        courseRow.add(courses);
        JSlider slider = new JSlider(0, 100, 75);
        courseRow.add(slider);
        p.add(courseRow);






        JPanel btnRow = new JPanel(new FlowLayout());
        JButton okBtn = new JButton("OK");
        btnRow.add(okBtn);
        JButton cancelBtn = new JButton("Cancel");
        btnRow.add(cancelBtn);
        p.add(btnRow);

        JScrollPane scrool = new JScrollPane(p);
        add(scrool);
        setTitle("Simple swing form");
        setDefaultLookAndFeelDecorated(true);
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new SwingForm();
    }
    
}
