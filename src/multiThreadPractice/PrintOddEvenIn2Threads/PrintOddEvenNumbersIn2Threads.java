package multiThreadPractice.PrintOddEvenIn2Threads;

public class PrintOddEvenNumbersIn2Threads {
    public static void main(String[] args) {
        NumberPrinter numberPrinter = new NumberPrinter(100);
        Runnable runnableOdd = () -> {
            try {
                numberPrinter.oddPrinter();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

        Runnable runnableEven = () -> {
            try {
                numberPrinter.evenPrinter();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

        Thread threadOdd = new Thread(runnableOdd);
        Thread threadEven = new Thread(runnableEven);

        threadOdd.start();
        threadEven.start();
    }
}
