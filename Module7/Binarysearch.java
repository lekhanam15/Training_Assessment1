package Module7;

public class Binarysearch {
    public static void main(String[] args) {
        int []arr={25,35,45,55,65,75,85};
        int target=65;
        int index=1;
        int low=0;
        int high= arr.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                index=mid;
                break;
            }
            else if(arr[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        if(index!=1){
            System.out.println("Elememt "+target+" found at "+index);
        }
        else{
            System.out.println("Target not found");
        }


    }
}
