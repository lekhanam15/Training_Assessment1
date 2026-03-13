package Module6;

import java.util.Arrays;

public class SecondLarge {
    public static void main(String[] args) {
        int []arr={45,65,35,85,90,68};
        System.out.println(Arrays.toString(arr));
        int largest = arr[0];
        int second = arr[0];

        for(int i = 0; i < arr.length; i++){
            if(arr[i] > largest){
                second = largest;
                largest = arr[i];
            }
        }

        System.out.println("Second Largest = " + second);

    }
}
