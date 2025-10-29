import java.rmi.*;

public class CalculatorServer {
    public static void main(String[] args) {
        try {
            CalculatorImpl calc = new CalculatorImpl();
            Naming.rebind("CalculatorService", calc);
            System.out.println("CalculatorService is ready.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
