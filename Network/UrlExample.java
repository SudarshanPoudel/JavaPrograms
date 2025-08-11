import java.io.InputStream;
import java.net.*;

public class UrlExample {
    public static void main(String[] args) {
        try {
            URI uri = new URI("https://www.example.com");
            URL url = uri.toURL();
            
            URLConnection conn = url.openConnection();
            InputStream ins = conn.getInputStream();
            int i;
            while ((i=ins.read()) != -1) {
                System.out.print((char)i);
            }

        }
        catch (Exception e) {
            System.out.println("Something went wrong.");
        }
    }
}
