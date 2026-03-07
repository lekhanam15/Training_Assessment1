package Module5;
//Write a program to demonstrate synchronization using a shared counter
class Counter {
    int count = 0;
    synchronized void increment() {
        count++;
    }
}
public class Synchronization {
    public static void main(String[] args) {
        Counter c = new Counter();
        c.increment();
        c.increment();
        System.out.println("Count: " + c.count);
    }

}
