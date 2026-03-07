package Module5;
//Create a thread using Thread class
class MyThread extends Thread{
    public void run(){
        System.out.println("Thread is running");
    }
}
public class threadd {
    public static void main(String[] args) {
        MyThread t1=new MyThread();
        System.out.println("State:"+t1.getState());
        t1.start();
    }
}
