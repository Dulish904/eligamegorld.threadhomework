import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
//        #1
//        TicTac ticTac = new TicTac();
//        ticTac.start();

//        #2

        int testNumber = 15;
        FizzBuzz fizzBuzz = new FizzBuzz(testNumber);
        ScheduledExecutorService schedule = Executors.newScheduledThreadPool(4);
        schedule.scheduleAtFixedRate(fizzBuzz::fizz, 0, 1, TimeUnit.SECONDS);
        schedule.scheduleAtFixedRate(fizzBuzz::buzz, 1, 1, TimeUnit.SECONDS);
        schedule.scheduleAtFixedRate(fizzBuzz::fizzBuzz, 2, 1, TimeUnit.SECONDS);
        schedule.scheduleAtFixedRate(fizzBuzz::number, 3, 1, TimeUnit.SECONDS);
        System.out.println("Main thread working!");

        schedule.awaitTermination(testNumber, TimeUnit.SECONDS);
        schedule.shutdown();

        System.out.println("All thread closed!");

    }
}