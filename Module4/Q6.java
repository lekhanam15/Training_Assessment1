package Module4;
//Write a program to demonstrate static variable and static method usage
public class Q6 {
    static String cartoon="Tom and Jerry";
    static void display(){
        System.out.println("Jerry is a smart mouse");
    }
    public static void main(String[] args) {
        System.out.println("Cartoon: "+Q6.cartoon);
        display();

    }
}