package multiThreadPractice.ThreadCreationAndBasics.Solution;

public class ThreadBasicsDemo {

    public static void main(String[] args) throws InterruptedException {

        Runnable task = new MyTask();

        // 1️⃣ Create 5 threads using Runnable
        for (int i = 1; i <= 5; i++) {
            Thread t = new Thread(task, "Worker-" + i);

            // NEW state
            System.out.println(t.getName() + " | State after creation: " + t.getState());

            // start() → new thread
            t.start();

            // RUNNABLE state (most likely)
            System.out.println(t.getName() + " | State after start(): " + t.getState());

            t.join(); // wait for thread to finish

            // TERMINATED state
            System.out.println(t.getName() + " | State after completion: " + t.getState());
            System.out.println("-----");
        }

        // 2️⃣ start() vs run()
        Thread demo = new Thread(task, "DemoThread");

        demo.run();   // runs on main thread
        demo.start(); // runs on new thread
    }
}
