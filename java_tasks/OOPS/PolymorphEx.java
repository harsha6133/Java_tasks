class Parent{
    public void m1(){
        System.out.println("Parent Method");
    }
}
class child extends Parent{
    public void m1(){
        System.out.println("Child Method");
    }
}
public class PolymorphEx {
    public static void sum(int a,int b){
        System.out.println("Int Sum : "+(a+b));
    }
    public static void sum(Double a,Double b){
        System.out.println("Double Sum : "+(a+b));
    }
    public static void main(String[] args) {
        Parent p=new Parent();
        child c=new child();

        p.m1();
        c.m1();

        sum(5.0, 6.0);
        sum(3,2);




        
    }
    
}
