package Module6;

import java.util.Arrays;

public class arraySum {
    public static void main(String[] args) {
        int []arr={3,5,20,40,57,75,80,1};
        System.out.println(Arrays.toString(arr));
        int sum=0;
        for(int i=0;i< arr.length;i++){
            sum+=arr[i];
        }
        System.out.println("The sum is "+sum);
    }
}
