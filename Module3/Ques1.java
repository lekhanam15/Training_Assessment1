package Module3;

public class Ques1 {
    int Square(int a){
        int square=a*a;
        return square;
    }
    public static void main(String[] args) {
        Ques1 ob=new Ques1();
        int n=ob.Square(6);
        System.out.println("The square is "+n);
    }
}
