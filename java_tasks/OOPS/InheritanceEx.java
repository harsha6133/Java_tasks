class Animal{
    public void sound(){
        System.out.println("Animal Sounds");
    }
}
class Dog extends Animal{
    @Override
    public void sound(){
        System.out.println("Dog Barking......");
    }
}

public class InheritanceEx {
    public static void main(String[] args) {
        Animal p=new Animal();
        Dog c=new Dog();

        p.sound();
        c.sound();
        
    }
    
}
