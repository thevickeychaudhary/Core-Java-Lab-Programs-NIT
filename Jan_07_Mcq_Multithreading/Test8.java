package Jan_07_Mcq_Multithreading;

class Test8 {
    public static void main(String[] args) {
        // Create an instance of Horse
        Horse h = new Horse();

        // Create two threads with names "MyHorse" and "YourHorse"
        Thread t1 = new Thread(h, "MyHorse");
        Thread t2 = new Thread(h, "YourHorse");

        // Start the threads
        t1.start();
        t2.start();
    }
}

class Horse implements Runnable {
    public void run() {
        // Print the name of the currently executing thread
        System.out.println(Thread.currentThread().getName() + " is running");
    }
}