package HandelingException;

public class Main {

   public static void main(String[] args) {

       int number1 = 60;
       int number2 = 0;

       System.out.println("Ahmed");

       try {

           //Code
           System.out.println(number1 / number2);

       } catch (ArithmeticException exception)

       {
           System.out.println(exception.getMessage());
       }
       finally
       {
           System.out.println("Abdo");
       }



   }
}
