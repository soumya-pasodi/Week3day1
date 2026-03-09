public class ThrowEx {
    public static void main(String[] args){
try{
    throw new ArithmeticException("Access denied"); //custom exception
    } catch(Exception e){
        System.out.println("Something went wrong");
    }
    finally{
        System.out.println("The try catch is Finished");
    }
}
}
