package Variables;
public class Final {
    final int a=10;
    public static void main(String[] args) {
        Final f=new Final();
        // f.a=20; Cannot re-assign to a final variable
        System.out.println(f.a);
        
    }
    
}
