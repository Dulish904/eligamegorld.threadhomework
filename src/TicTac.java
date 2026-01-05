public class TicTac {
    private int time = 0;

    public synchronized int getTime() {
        return time;
    }

    public synchronized void updateTime() {
        time++;
        notifyAll();
    }

    public void start() {
        Thread oneSecondThread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                updateTime();
                System.out.println("time = " + time);
            }
        });
        Thread fiveSecondThread = new Thread(() -> {
            try {
            while (true) {
                synchronized (this) {
                    wait();
                    while (time % 5 != 0) {
                        wait();
                    }
                    System.out.println("Минуло 5 секунд");

                }
            }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        oneSecondThread.start();
        fiveSecondThread.start();
    }
}
