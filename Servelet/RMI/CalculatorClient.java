import java.rmi.*;

public class CalculatorClient {
    public static void main(String[] args) {
        try {
            Calculator calc = (Calculator) Naming.lookup("rmi://localhost:5000/CalculatorService");
            int result = calc.add(5, 3);
            System.out.println("Result of 5 + 3 = " + result);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
