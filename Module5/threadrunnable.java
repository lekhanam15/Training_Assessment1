package Module5;
// Create a thread using Runnable interface
class threadrunnable implements Runnable {
    public void run() {
        System.out.println("Thread using Runnable");
    }

    public static void main(String[] args) {
        threadrunnable obj = new threadrunnable();
        Thread t = new Thread(obj);
        t.start();
    }
}
