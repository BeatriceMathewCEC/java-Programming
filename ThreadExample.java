class TableThread extends Thread {
    public void run() {
        System.out.println("Multiplication Table of 5:");
        for (int i = 1; i <= 10; i++) {
            System.out.println("5 x " + i + " = " + (5 * i) +"\n");
            try {
                Thread.sleep(500); 
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class PrimeThread extends Thread {
    int n;

    PrimeThread(int n) {
        this.n = n;
    }

    public void run() {
        System.out.println("\nFirst " + n + " Prime Numbers:");
        int count = 0, num = 2;

        while (count < n) {
            if (isPrime(num)) {
                System.out.print("\n"+num + "  \n");
                count++;
            }
            num++;
            try {
                Thread.sleep(300); 
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }

   
    boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }
}


public class ThreadExample {
    public static void main(String[] args) {
        TableThread t1 = new TableThread();
        PrimeThread t2 = new PrimeThread(10); 

        t1.start(); 
        t2.start(); 
    }
}
