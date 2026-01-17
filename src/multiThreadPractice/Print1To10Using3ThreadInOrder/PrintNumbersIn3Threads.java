package multiThreadPractice.Print1To10Using3ThreadInOrder;

public class PrintNumbersIn3Threads {
    public static void main(String[] args) {
        NumberPrinter numberPrinter = new NumberPrinter();
        Thread thread1 = new Thread(() -> {
            try {
                numberPrinter.printNumberWithRemainderZero();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread thread2 = new Thread(() -> {
            try {
                numberPrinter.printNumberWithRemainderOne();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread thread3 = new Thread(() -> {
            try {
                numberPrinter.printNumberWithRemainderTwo();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        thread1.start();
        thread2.start();
        thread3.start();
    }
}
