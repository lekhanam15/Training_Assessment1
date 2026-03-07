package Module4;
//Write a small program to demonstrate Garbage Collection using System.gc()
public class Q7 {
    public void finalize(){
        System.out.println("Garbage Collected");
    }
    public static void main(String[] args) {
        Q7 r=new Q7();
        r=null;
        System.gc();
    }
}

