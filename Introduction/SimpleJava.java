import java.util.*;

class Hello
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("What is your name");
        String str = sc.nextLine();
        System.out.println("Your name is " + str);

        sc.close();
    }
}