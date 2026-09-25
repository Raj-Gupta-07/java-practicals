class SharedData {
    int number;
    boolean available = false;

    synchronized void setNumber(int n) {
        number = n;
        available = true;
        notify();
    }

    synchronized int getNumber() throws InterruptedException {
        while (!available) {
            wait();
        }

        available = false;
        notify();
        return number;
    }
}

class FibonacciThread extends Thread {
    SharedData data;

    FibonacciThread(SharedData data) {
        this.data = data;
    }

    public void run() {
        int a = 0;
        int b = 1;

        while (a <= 20) {
            data.setNumber(a);

            int next = a + b;
            a = b;
            b = next;
        }
    }
}

class SquareThread extends Thread {
    SharedData data;

    SquareThread(SharedData data) {
        this.data = data;
    }

    public void run() {
        try {
            while (true) {
                int n = data.getNumber();

                System.out.println("Fibonacci: " + n);
                System.out.println("Square: " + (n * n));

                if (n == 13) {
                    break;
                }
            }
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted");
        }
    }
}

public class FibonacciSquare {
    public static void main(String[] args) {
        SharedData data = new SharedData();

        FibonacciThread f = new FibonacciThread(data);
        SquareThread s = new SquareThread(data);

        f.start();
        s.start();
    }
}
