public class Trycatch{
    public static void main(String[] args){
try{
    int[] myNumbers ={ 10,32, 23 };
    System.out.println(myNumbers[10]);
    } catch(Exception e){
        System.out.println("Something went wrong");
    }
}
}