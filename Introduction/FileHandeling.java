import java.io.*;

public class FileHandeling {
    public static void main(String[] args)
    {
        try{
            FileInputStream fis = new FileInputStream("test.txt");
            FileOutputStream fos = new FileOutputStream("test2.txt");
            int d;
            while ((d = fis.read()) != -1) {
                fos.write(d);
            }

            System.out.println("Data copied");

            fis.close();
            fos.close();
        }
        catch (IOException e)
        {
            System.out.println("IO Error");
        }
    }
}
