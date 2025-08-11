import java.net.*;
import java.io.*;
import java.util.Scanner;


public class AddClient {
    public static void main (String[] args) throws IOException
    {
        Socket client = new Socket("localhost", 1254);

        Scanner ins = new Scanner(client.getInputStream());
        PrintWriter outs = new PrintWriter(client.getOutputStream(), true);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number : ");
        String num = scanner.nextLine();
        outs.println(num);
        System.out.print("Enter second number : ");
        num = scanner.nextLine();
        outs.println(num);

        String res = ins.nextLine();
        System.out.println("Sum is : " + res);

        scanner.close();
        outs.close();
        ins.close();
        client.close();
    }
}
