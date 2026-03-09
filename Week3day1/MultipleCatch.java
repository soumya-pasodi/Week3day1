public class MultipleCatch {
    public static void main(String[] args) {
        try{
            int a= 10;
            int b= 0;
            int result = a/b;
            System.out.println("Result: "+result);
            int [] arr={1,2,3,4,8,9};
            System.out.println(arr[8]);
        }
        catch(ArithmeticException | ArrayIndexOutOfBoundsException e){
            System.out.println("Exception Occured: " +e);
        }
        System.out.println("Program Continues...!!!");
    }
}
