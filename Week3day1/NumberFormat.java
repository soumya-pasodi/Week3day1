import java.util.Scanner;
public class NumberFormat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try{
            System.out.println("Enter string input");
            String A = sc.nextLine();
            int num= Integer.parseInt(A); -//convert String to integer
            System.out.println("the Number is" +num);
        }
        catch(NumberFormatException e){
            System.out.println("Number format Exception");
        }
    }
}
