package Module4;
//Create an interface Vehicle with method start(). Implement it in Car class
interface Vehicle {
    void start();
}
class Car implements Vehicle{
    @Override
    public void start(){
        System.out.println("Car is starting");
    }

}
public class Q2 {
    public static void main(String[] args) {
        Vehicle v=new Car();
        v.start();
    }
}
