package Module5;
//Write a program using try-catch-finally block
public class TryCatchFinally {
    public static void main(String[] args) {

        try {
            int x = 10 / 0;
        } catch (Exception e) {
            System.out.println("Exception occurred");
        } finally {
            System.out.println("Finally block executed");
        }
    }
}
