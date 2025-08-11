import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ServerChat {
    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(1254);
        Socket client = server.accept();

        Scanner ins = new Scanner(client.getInputStream());
        PrintWriter outs = new PrintWriter(client.getOutputStream(), true); // autoFlush enabled

        String clientMsg;
        String serverMsg;
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.print("Server: ");
            serverMsg = scanner.nextLine();
            outs.println(serverMsg); // send with newline

            clientMsg = ins.nextLine();
            System.out.println("Client: " + clientMsg);

        } while (!serverMsg.equalsIgnoreCase("Bye") && !clientMsg.equalsIgnoreCase("Bye"));

        scanner.close();
        ins.close();
        outs.close();
        client.close();
        server.close();
    }
}
