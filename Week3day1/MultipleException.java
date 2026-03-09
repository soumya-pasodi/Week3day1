public class MultipleException {
    public static void main(String[] args) {
    try{
    int[] myNumbers ={ 10,32, 23 };
     int result = 10/0;
    System.out.println(myNumbers[10]);
   
    } 
    catch(ArrayIndexOutOfBoundsException e){
        System.out.println("Array index doesnt exist");
    }
    catch(ArithmeticException e){
        System.out.println("Cannot divide the number by zero");
    }
    catch(Exception e){
        System.out.println("Something else went wrong");
    }
    }
}
