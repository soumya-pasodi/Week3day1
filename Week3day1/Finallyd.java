import java.util.Scanner;
public class Finallyd {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        try{
            System.out.println("Enter the 1st value:");
            float num1 = s.nextInt();
            System.out.println("Enter the 2nd Value");
            float num2 = s.nextInt();
            float result = num1/num2;
            System.out.println("Result : " + result);
        } 
        catch(Exception e){
            System.out.println("Cannot divide by zero");
        }   
        finally{
            System.out.println("Program Excecuted");
        }    
     }
    }
    

