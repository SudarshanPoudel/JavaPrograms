import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class EventKeyboard extends JFrame
{
    JTextField firstNum, secondNum;
    JLabel result;
    public EventKeyboard()
    {
        setTitle("Simple Calculator");
        setDefaultLookAndFeelDecorated(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        setSize(300, 400);
     
        firstNum = new JTextField(10);
        add(firstNum);
        secondNum = new JTextField(10);
        add(secondNum);

        JButton calculate = new JButton("Calculate");
        calculate.addActionListener(new ActionHandeler());
        calculate.addKeyListener(new KeyHandeler());
        add(calculate);

        result = new JLabel();
        add(result);

        setVisible(true);

    }
    
    class ActionHandeler implements ActionListener
    {
        @Override
        public void actionPerformed(ActionEvent e)
        {
            result.setText("Click 'a' for Addition and 's' for Substraction");
            
        }
    }

     
    class KeyHandeler extends KeyAdapter
    {
        @Override
        public void keyPressed(KeyEvent e)
        {
            try {
                int a = Integer.parseInt(firstNum.getText());
                int b = Integer.parseInt(secondNum.getText());
                if(e.getKeyChar() == 'a'){
                    result.setText(String.valueOf(a+b));
                }
                else if(e.getKeyChar() == 's')
                {
                    result.setText(String.valueOf(a-b));
                }
                else {
                    result.setText("Invalid key");
                }
            }
            catch (NumberFormatException ex) {
                result.setText("Invalid input format");
            }
        }
    }

    

    public static void main(String[] args) {
        new EventKeyboard();
    }
    
}
