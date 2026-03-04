package Module3;
class Calculator{
    void add(int a,int b){
        System.out.println("Sum:"+(a+b));
    }
    void Subtract(int a,int b){
        System.out.println("Diff:"+(a-b));
    }
}

public class Ques4 {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        calc.add(10,5);
        calc.Subtract(10,5);
    }
}
