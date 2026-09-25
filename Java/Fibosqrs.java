class SharedData {
    private int number;
    private boolean available = false;

    // Method to store Fibonacci number
    public synchronized void put(int num) {
        while (available) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        number = num;
        available = true;
        System.out.println("Fibonacci Number: " + num);
        notify();
    }

    // Method to retrieve Fibonacci number
    public synchronized int get() {
        while (!available) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        available = false;
        notify();
        return number;
    }
}

// Thread to generate Fibonacci numbers
class FibonacciThread extends Thread {
    private SharedData data;

    FibonacciThread(SharedData data) {
        this.data = data;
    }

    public void run() {
        int a = 0, b = 1;

        while (a <= 20) {
            data.put(a);

            int next = a + b;
            a = b;
            b = next;
        }

        // End signal
        data.put(-1);
    }
}

// Thread to calculate squares
class SquareThread extends Thread {
    private SharedData data;

    SquareThread(SharedData data) {
        this.data = data;
    }

    public void run() {
        while (true) {
            int num = data.get();

            if (num == -1)
                break;

            System.out.println("Square of " + num + " = " + (num * num));
        }
    }
}

public class FibonacciSquareDemo {
    public static void main(String[] args) {
        SharedData data = new SharedData();

        FibonacciThread fibThread = new FibonacciThread(data);
        SquareThread squareThread = new SquareThread(data);

        fibThread.start();
        squareThread.start();

        try {
            fibThread.join();
            squareThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Processing Completed.");
    }
}