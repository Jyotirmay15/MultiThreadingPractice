package LamdaExpressions;

public class LamdaExpression  {


    public static void main(String[] args) {
        Runnable runnable = () -> System.out.println("Coming from runnable");
        Thread thread1 = new Thread(runnable);

        thread1.start();
    }
}
