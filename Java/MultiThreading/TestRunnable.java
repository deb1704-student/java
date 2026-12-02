import java.util.*;

class MyThread implements Runnable {
    private String name;
    private int n;

    MyThread(String s, int m) {
        this.name = s;
        this.n = m;
    }

    public void run() {
        System.out.println(name + " Thread: Started");
        if (n < 0) {
            System.out.println(name + " Thread: ERROR");
        } else {
            long fact = 1;
            for (int i = 1; i < n; i++) {
                fact *= i;
            }
            System.out.println(name + "Thread:" + fact);
        }
        System.out.println(name + "Thread: Ended");
    }
}

public class TestRunnable {
    public static void main(String[] args) {
        System.out.println("Main Thread: Started");

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        MyThread mt1 = new MyThread("Factorial", n);
        Thread nt1 = new Thread(mt1);
        nt1.start();
        System.out.println("Main Thread: Ended");
    }
}
