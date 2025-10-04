
public class equals {
    public static void main(String[] args) {
        String str1="Harsha";
        String str2=new String("Harsha");
        String str3="Harsha";
        System.out.println(str1==str2);// False (Compares object reference)
        System.out.println(str1==str3);// true (Same reference)
        System.out.println(str1.equals(str2));// true (Compares actual values)
    }
    
}
