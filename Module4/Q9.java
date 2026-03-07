package Module4;
// Create a final class and show that it cannot be inherited
final class UltimateBase {
    void show() {
        System.out.println("I am the final destination.");
    }
}

//The below block shows an error cannot inherit from final
/*class SubClass extends UltimateBase {
}*/

public class Q9 {
    public static void main(String[] args) {
        UltimateBase obj = new UltimateBase();
        obj.show();
        System.out.println("The program works, but try uncommenting the SubClass");
    }
}

