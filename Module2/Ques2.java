package Module2;
import java.util.Scanner;
public class Ques2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the first number:");
        double a= sc.nextDouble();
        System.out.println("Enter the second number:");
        double b= sc.nextDouble();
        System.out.println("Enter the third number:");
        double c= sc.nextDouble();
        if(a>b && a>c){
            System.out.println("a is the largest number");
        }
        else if(b>a && b>c){
            System.out.println("b is the largest number");
        }
        else{
            System.out.println("c is the largest number");
        }
    }
}
