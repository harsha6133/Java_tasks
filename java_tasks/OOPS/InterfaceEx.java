
interface Animal{
    public void sound();
}
class Dog implements Animal{
    public void sound(){
        System.out.println("Dog Barks");
    }
}
class Cat implements Animal{
    public void sound(){
        System.out.println("Cat meows");
    }
}
public class InterfaceEx {
    public static void main(String[] args) {
        Animal d=new Dog();
        Animal c=new Cat();
        
        d.sound();
        c.sound();
    }
    
}
