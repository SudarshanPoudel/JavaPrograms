import java.net.*;
import java.io.*;
import java.util.Scanner;


public class FileClient {
    public static void main (String[] args) throws IOException
    {
        Socket socket = new Socket("localhost", 1254);
        Scanner ins = new Scanner(socket.getInputStream());
        PrintWriter outs = new PrintWriter(socket.getOutputStream(), true);


        String request = "GET text.txt";
        outs.println(request);

        String message = ins.nextLine();
        if (message.equals("OK")){
            StringBuilder content = new StringBuilder();
            while (ins.hasNextLine()) {
                content.append(ins.nextLine()).append("\n");
            }
            System.out.println(content.toString());
        }
        else {
            System.out.println(message);
        }

        ins.close();
        outs.close();
        socket.close();
    }
}
