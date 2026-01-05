public class FizzBuzz {
    private final int n;
    private int current = 1;

    public FizzBuzz(int counter) {
        this.n = counter;
    }

    public synchronized void fizz() {
        while (current <= n) {
            while (current <= n && !(current % 3 == 0 && current % 5 != 0)) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            if (current <= n) {
                System.out.println(current + " Fizz");
                current++;
                notifyAll();
            }
        }
    }

    public synchronized void buzz() {
        while (current <= n) {
            while (current <= n && !(current % 3 != 0 && current % 5 == 0)) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            if (current <= n) {
                System.out.println(current + " Buzz");
                current++;
                notifyAll();
            }
        }
    }

    public synchronized void fizzBuzz() {
        while (current <= n) {
            while (current <= n && !(current % 3 == 0 && current % 5 == 0)) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            if (current <= n) {
                System.out.println(current + " FizzBuzz");
                current++;
                notifyAll();
            }
        }
    }

    public synchronized void number() {
        while (current <= n) {
            while (current <= n && !(current % 3 != 0 && current % 5 != 0)) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            if (current <= n) {
                System.out.println(current);
                current++;
                notifyAll();
            }
        }
    }

}
