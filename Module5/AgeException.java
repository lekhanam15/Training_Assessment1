package Module5;
//Write a program that throws an exception if age is less than 18
public class AgeException {
    public static void main(String[] args) {

        int age = 16;

        if(age < 18) {
            throw new ArithmeticException("Age must be 18 or above");
        }

        System.out.println("Eligible");
    }
}
