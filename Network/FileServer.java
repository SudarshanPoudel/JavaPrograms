import java.net.*;
import java.io.*;
import java.util.Scanner;

public class FileServer {
    public static void main (String[] args) throws IOException
    {
        ServerSocket serverSocket = new ServerSocket(1254);
        Socket socket = serverSocket.accept();

        Scanner ins = new Scanner(socket.getInputStream());
        PrintWriter outs = new PrintWriter(socket.getOutputStream(), true);
        String request = ins.nextLine();
        String[] parts = request.split(" ");

        if(parts[0].equals("GET") && parts.length == 2)
        {
            String filename = parts[1];

            try {
                FileReader fr = new FileReader(filename);

                outs.println("OK");
                int ch;
                while((ch = fr.read()) != -1)
                {
                    outs.print((char)ch);
                }
                fr.close();
            }
            catch(FileNotFoundException e)
            {
                outs.println("ERROR: NO SUCH FILE");
            }
        } else {
            outs.println("ERROR: INVALID REQUEST FORMAT");
        }

        outs.close();
        ins.close();
        socket.close();
        serverSocket.close();
    }
    
}
