package multiThreadPractice.PrintOddEvenIn2Threads;

public class NumberPrinter {
    int number = 1;
    int limit;
    final Object lock = new Object();

    NumberPrinter(int limit) {
        this.limit = limit;
        System.out.println("Limit: " + limit);
    }

    public void oddPrinter() throws InterruptedException {
        synchronized (lock) {
            while (number < limit) {
                while (number % 2 == 0) {
                    lock.wait();
                }
                System.out.println("Odd: " + number);
                number++;
                lock.notifyAll();
            }
        }

    }

    public void evenPrinter() throws InterruptedException {
        synchronized (lock) {
            while (number < limit) {
                while (number % 2 != 0) {
                    lock.wait();
                }
                System.out.println("Even: " + number);
                number++;
                lock.notifyAll();
            }
        }
    }
}
