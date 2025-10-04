
public class ExceptionEx {
    public static void main(String[] args) {
        try{
            int a=10;
            // int b=0;//it causes exception and catch block will execute
            int b=2;
            System.out.println(a/b);
        }
        catch(ArithmeticException e){
            System.out.println("a cannot be divided by 0");
        }
        finally{
            System.out.println("Finally Block Executed.....");//Always Executes
        }
    }
    
}
