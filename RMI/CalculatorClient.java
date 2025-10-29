import java.rmi.*;

public class CalculatorClient {
    public static void main(String[] args) {
        try {
            Calculator calc = (Calculator) Naming.lookup("rmi://localhost/CalculatorService");
            int result = calc.add(1, 2);
            System.out.println("Result of 1 + 2 = " + result);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
