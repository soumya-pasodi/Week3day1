public class FinallyEx {
    public static void main(String[] args){
try{
    int[] myNumbers ={ 10,32, 23 };
    System.out.println(myNumbers[10]);
    } catch(Exception e){
        System.out.println("Something went wrong");
    }
    finally{
        System.out.println("The try catch is Finished");
    }
}
}
