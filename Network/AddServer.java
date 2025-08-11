import java.net.*;
import java.io.*;
import java.util.Scanner;

public class AddServer {
    public static void main (String[] args) throws IOException
    {
        ServerSocket server = new ServerSocket(1254);
        Socket client = server.accept();

        Scanner ins = new Scanner(client.getInputStream());
        PrintWriter outs = new PrintWriter(client.getOutputStream(), true);

        String first = ins.nextLine();
        String second = ins.nextLine();

        int sum = Integer.parseInt(first) + Integer.parseInt(second);
        outs.println(sum);

        ins.close();
        outs.close();
        client.close();
        server.close();
    }
}
