package Module4;
//Write a program to show that String objects are immutable
public class Q3 {
    public static void main(String[] args) {
        String s1="Java";
        s1.concat("Programming"); //Strings are immutable
        System.out.println(s1);
        s1=s1.concat(" Programming");
        System.out.println(s1);

    }
}
