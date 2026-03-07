package Module5;
//Explain and demonstrate thread life cycle using a simple program
class Lifecycle extends Thread{
    public void run() {
        System.out.println("Thread Running");
    }
    public static void main(String[] args) {
        Lifecycle t = new Lifecycle();
        System.out.println("Thread State: " + t.getState());
        t.start();
        System.out.println("Thread State After Start: " + t.getState());
    }
}
