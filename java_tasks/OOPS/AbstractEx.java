abstract class Shape{
    abstract void Area();
}

class Circle extends Shape{
    int radius=5;
    @Override
    void Area() {
        System.out.println("Area of Circle : "+(3.14*radius*radius));
    }
    
}
class Rectangle extends Shape{
    int length=10;
    int breadth=5;
    @Override
    void Area() {
        System.out.println("Area of rectangle :"+(length*breadth));
    }
    
}
public class AbstractEx {
    public static void main(String[] args) {
        Shape obj1=new Circle();
        Shape obj2=new Rectangle();

        obj1.Area();
        obj2.Area();
        
    }
    
}
