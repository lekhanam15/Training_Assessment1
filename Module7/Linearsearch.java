package Module7;

public class Linearsearch {
    public static void main(String[] args) {
        int []arr={45,70,34,22,62,58,43};
        int target=56;
        int index=-1;
        boolean found=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                found=true;
                index=i;
                break;
            }
        }
        if(found){
            System.out.println("The number "+target+" is found at index "+index);
        }
        else {
            System.out.println("The number "+target+" is not found");
        }
    }
}
