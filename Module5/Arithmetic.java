package Module5;
//Write a program to handle ArithmeticException using try-catch
import java.util.Scanner;
public class Arithmetic {
    static void FetchElement(int n, int d) throws ArithmeticException {
        if (d == 0) {
            throw new ArithmeticException("not divisible by zero");
        } else {
            System.out.println(n / d);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter numerator: ");
        int n= sc.nextInt();
        System.out.println("Enter denominator:");
        int d=sc.nextInt();
        try{
            FetchElement(n,d);
        }
        catch (ArithmeticException e){
            System.out.println("Caught Exception "+e.getMessage());
        }
    }
}
