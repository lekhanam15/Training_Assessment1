package Module6;

import java.util.Arrays;

public class LargeSmall {
    public static void main(String[] args) {
        int []arr={34,6,45,56,33,12,8,25};
        int largest = arr[0];
        int smallest = arr[0];
        for(int i = 1; i < arr.length; i++) {
            if(arr[i] > largest) {
                largest = arr[i];
            }
            if(arr[i] < smallest) {
                smallest = arr[i];
            }
        }
        System.out.println("Largest: " + largest);
        System.out.println("Smallest: " + smallest);
    }
}
