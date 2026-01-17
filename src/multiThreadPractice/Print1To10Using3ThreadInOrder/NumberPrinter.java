package multiThreadPractice.Print1To10Using3ThreadInOrder;

public class NumberPrinter {

    Object lock = new Object();
    int number = 1;

    public void printNumberWithRemainderZero () throws InterruptedException {
        synchronized (lock) {
            while(number<=10) {
                while(number%3!=0) {
                    lock.wait();
                }
                System.out.println("Number from printNumberWithRemainderZero: " + number);
                number++;
                lock.notifyAll();
            }
        }
    }

    public void printNumberWithRemainderOne () throws InterruptedException {
        synchronized (lock) {
            while(number<=10) {
                while(number%3!=1) {
                    lock.wait();
                }
                System.out.println("Number from printNumberWithRemainderOne: " + number);
                number++;
                lock.notifyAll();
            }
        }
    }

    public void printNumberWithRemainderTwo () throws InterruptedException {
        synchronized (lock) {
            while(number<=10) {
                while(number%3!=2) {
                    lock.wait();
                }
                System.out.println("Number from printNumberWithRemainderTwo: " + number);
                number++;
                lock.notifyAll();
            }
        }
    }
}
