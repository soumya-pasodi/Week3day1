public class NestedTryCatch {
    public static void main(String[] args) {
        try{
            try{
                int a =10/0;
            }
                catch(ArithmeticException e){
                    System.out.println("Inner catch:Cannot divide by zero");
                }
                int [] arr = {10,20,30};
                System.out.println(arr[8]);
                 
        }
         catch(ArrayIndexOutOfBoundsException e){
                    System.out.println("outer catch:Array index out of bounds");
                }            

        }
    }

