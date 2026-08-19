package Threads;

// 2. Print Even and Odd Numbers Using Two Threads

class nums {

    static int c = 1;           
    static final int limit = 11; 
    
    //✔ A static synchronized method locks on the Class object, not an instance.

    public static synchronized void even() {
        while (c < limit) {
            while (c % 2 != 0) {
                try {
                    nums.class.wait();   // static method -> use class monitor lock
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            System.out.println(Thread.currentThread().getName() + " " + c);
            c++;

            nums.class.notifyAll();
        }
    }

    public static synchronized void odd() {
        while (c < limit) {
            while (c % 2 != 1) {
                try {
                    nums.class.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            System.out.println(Thread.currentThread().getName() + " " + c);
            c++;

            nums.class.notifyAll();
        }
    }
}

class even extends nums implements Runnable {
    @Override
    public void run() {
        nums.even();
    }
}

class odd extends nums implements Runnable {
    @Override
    public void run() {
        nums.odd();
    }
}

public class q2 {

    public static void main(String[] args) {
        Thread e = new Thread(new even(), "Even_Thread");
        Thread o = new Thread(new odd(), "Odd_Thread");

        e.start();
        o.start();
    }
}