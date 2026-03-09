public class FileSimulation {
    public static void main(String[] args) {
        String file1 = "review.docx";
        try{
            System.out.println("Resource Opened" +file1);
            int a= 10/0;
        }
        catch(Exception e){
            System.out.println("Exception Occured while working with file");
        }
        finally{
            System.out.println("Resource closed" +file1);
        }
    }
}
