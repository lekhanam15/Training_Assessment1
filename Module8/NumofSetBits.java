package Module8;

public class NumofSetBits {
    public static void main(String[] args) {
        int num = 8;
        int count = 0;
        while(num > 0){
            count += num & 1;
            num >>= 1;
        }
        System.out.println("Set Bits = " + count);
    }
}
