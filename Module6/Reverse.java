package Module6;

import java.util.Arrays;

public class Reverse {
    public static void main(String[] args) {
        int []arr={34,25,67,48,12,5};
        System.out.println(Arrays.toString(arr));
        for(int i=arr.length-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
    }
}
