package Module3;
class Car {
    String brand;
    int year;
    Car(String b, int y) {
        brand = b;
        year = y;
    }
    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);
    }
}

public class Ques5 {
    public static void main(String[] args) {
        // Constructor is called here
        Car c1 = new Car("Maruti Suzuki", 2020);

        c1.display();
    }
}
