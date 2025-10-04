
public class Multiplecatch{
    public static void main(String[] args) {
        try{
            int a=10;
            String str=null;
            int b=0;
            int[] arr=new int[2];
            // System.out.println(a/b);
            // System.out.println(str.length());
            System.out.println(arr[2]);
        }
        catch(ArithmeticException ae){
            System.out.println("Arithmetic Exception :"+ae.getMessage());
        }
        catch(NullPointerException npe){
            System.out.println("Null Pointer Exception : "+npe.getMessage());
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Out of bounds : "+e.getMessage());
        }
    }
    
}
