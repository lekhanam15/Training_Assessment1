package Module6;

public class MissingNum {
    public static void main(String[] args) {
        int []arr={1,2,3,4,5,0,7,8};
        int n=arr.length;
        int expectedSum=n*(n+1)/2;
        int actualSum=0;
        for(int x:arr){
            actualSum+=x;
        }
        System.out.println("Missing number is "+(expectedSum-actualSum));
    }
}
