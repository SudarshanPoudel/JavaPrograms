import java.awt.*;

public class LayoutCard
{
    static CardLayout cl = new CardLayout();
    Frame f;
    Panel p1, p2, p3;
    public LayoutCard()
    {        
        f = new Frame("Card layout");
        p1 = new Panel();
        p1.add(new Label("Panel 1"));
        
        p2 = new Panel();
        p2.add(new Label("Panel 2"));
        
        p3 = new Panel();
        p3.add(new Label("Panel 3"));

        f.add(p1);
        f.add(p2);
        f.add(p3);
        f.setLayout(cl);
        f.setSize(200,300);
        f.setVisible(true);
        
        new Thread(new LoopOver()).start();
    }

    class LoopOver implements Runnable{
        @Override
        public void run() {
            try {
                while (true) {
                    Thread.sleep(2000);
                    cl.next(f);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new LayoutCard();
    }
}
