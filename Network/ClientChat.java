import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ClientChat {
    public static void main(String[] args) throws IOException {
        Socket client = new Socket("localhost", 1254);
        Scanner ins = new Scanner(client.getInputStream());
        PrintWriter outs = new PrintWriter(client.getOutputStream(), true); // autoFlush enabled

        String clientMsg;
        String serverMsg;
        Scanner scanner = new Scanner(System.in);

        do {
            serverMsg = ins.nextLine();
            System.out.println("Server: " + serverMsg);

            System.out.print("Client: ");
            clientMsg = scanner.nextLine();
            outs.println(clientMsg); // send with newline

        } while (!serverMsg.equalsIgnoreCase("Bye") && !clientMsg.equalsIgnoreCase("Bye"));

        scanner.close();
        ins.close();
        outs.close();
        client.close();
    }
}
