import javax.swing.*;

public class SwingDialog extends JFrame {
    public SwingDialog() {
        setSize(400, 400);

        JOptionPane.showConfirmDialog(this, "Are you a student", "Question", JOptionPane.YES_NO_CANCEL_OPTION);
        JOptionPane.showMessageDialog(this, "Thank you", "Message", JOptionPane.INFORMATION_MESSAGE);
        JOptionPane.showInputDialog(this, "Then what are you", "Input");

        String[] options = { "Teacher", "Driver" };
        JOptionPane.showOptionDialog(this, "Click One", "Select", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
    }

    public static void main(String[] args) {
        new SwingDialog();
    }
}
