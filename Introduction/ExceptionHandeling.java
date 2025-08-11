
public class ExceptionHandeling {
    public static class InvalidAgeException extends Exception
    {
        public InvalidAgeException()
        {
            super("Age must be greater than 18");
        }
    }

    public static void main(String[] args) {
        try {
            int age = 15;
            if(age < 18){
                throw new InvalidAgeException();
            }
        }
        catch(InvalidAgeException e){
            System.out.println("Caught checked exception: " + e.getMessage());
        }
        finally{
            System.out.println("DONE");
        }
    }
}
