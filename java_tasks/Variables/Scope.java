
public class Scope {
    int a=10;//Instance Variable (Scope :within the class)
    static int b=20;// Static Variable(Scope :within the class)
    public static void main(String[] args) {
        int c=30;//local variable (Scope :within the method only)
        Scope s1=new Scope();
        Scope s2=new Scope();
        System.out.println("c : "+c);
        System.out.println("Before Change ");
        System.out.println("a : "+s1.a);//a=10 for s1 object
        System.out.println("a : "+s2.a);//a=10 for s2 object
        System.out.println("b : "+s1.b);//b=20 for every object in class
        System.out.println("b : "+s2.b);//b=20 for every object in class
        s2.a=40;//changed the value of s2 object a variable
        s2.b=50;//changed the value for every object in class
        System.out.println("After Change ");
        System.out.println("a : "+s1.a);//a=10 for s1 object
        System.out.println("a : "+s2.a);//a=40 for s2 object
        System.out.println("b : "+s1.b);//b=50 for every object in class
        System.out.println("b : "+s2.b);//b=50 for every pbject in class
    }
    
}
