import java.util.Scanner;
public class Divide {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the Value of A");
        int A = sc.nextInt();
        System.out.println("Enter the Value of B");
        int B = sc.nextInt();
        try{
            int result = A/B;
            System.out.println("result= "+result);
        }
        catch(ArithmeticException e){
            System.out.println("Cannot divide by zero");
        }
        }


    }

