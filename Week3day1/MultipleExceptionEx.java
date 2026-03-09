public class MultipleExceptionEx {
    public static void main(String[] args) {
        try{
            int[] arr={1,2,3,4,5};
            System.out.println(arr[7]);
            int a=10;
            int b=0;
            int result=a/b;
            System.out.println("Result: " +result);
        }
        catch(ArithmeticException e){
            System.out.println("Cannot divisible by 0");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("array index is not valid");
        }
    }
}
