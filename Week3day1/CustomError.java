import java.util.Scanner;
public class CustomError {
    public static void main(String[] args) {
        try{
            Scanner s = new Scanner(System.in);
            System.out.println("Enter the Value of a");
            int a =s.nextInt();
            System.out.println("Enter the value of b");
            int b = s.nextInt();
            int Result = a/b;
            System.out.println("Result: "+Result);
        }
        catch(ArithmeticException e){
            System.out.println("Error: Divison by zero is not allowed");
        }
    }
}
