package Module4;
//Create an abstract class Shape with an abstract method display(). Implement it in Circle class
abstract class Shape{
    abstract void display();
}
class Circle extends Shape{
    @Override
    void display(){
        System.out.println("It's a circle");
    }
}
public class Q1 {
    public static void main(String[] args) {
        Shape s=new Circle();
        s.display();
    }
}
