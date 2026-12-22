
package process;
import java.util.*;


import java.util.*;

import java.util.*;
import java.util.*;


class Process {
    String name;
    int time;
    int waiting = 0;

    public Process(String name, int time) {
        this.name = name;
        this.time = time;
    }
}

public class SchedulerProject {

    
    public static void starvationProblem() {
        System.out.println("\n--- Starvation Problem ---");

        Queue<Process> q = new LinkedList<>();
        Process longProcess = new Process("P1_LONG", 10);

        q.add(longProcess);

        int time = 0;

        while (time < 20) {

            q.add(new Process("Short_" + time, 1));

            Process p = q.poll();

            System.out.println("Running: " + p.name);

            p.time--;

            if (p.time > 0) {
                q.add(p);
            }

            time++;
        }

        System.out.println("Problem: Long process barely runs → Starvation");
    }


    public static void starvationSolution() {
        System.out.println("\n--- Starvation Solution (Real Aging) ---");

        List<Process> list = new ArrayList<>();

        list.add(new Process("P1_LONG", 10));
        list.add(new Process("P2", 2));
        list.add(new Process("P3", 2));

        int time = 0;

        while (!list.isEmpty()) {

            for (Process p : list) {
                p.waiting++;
            }

            Process current = Collections.max(list, Comparator.comparingInt(p -> p.waiting));

            System.out.println("Running: " + current.name);

            current.time--;
            current.waiting = 0; 

            if (current.time == 0) {
                System.out.println(current.name + " finished");
                list.remove(current);
            }

            time++;
        }

        System.out.println("Solution: Aging prevents starvation (fair scheduling)");
    }

    public static void overloadProblem() {
        System.out.println("\n--- Overload Problem ---");

        Queue<Process> q = new LinkedList<>();

        for (int i = 1; i <= 20; i++) {
            q.add(new Process("P" + i, 3));
        }

        int waitingTime = 0;
        int currentTime = 0;

        while (!q.isEmpty()) {
            Process p = q.poll();

            System.out.println("Running: " + p.name);

            waitingTime += currentTime;
            currentTime += p.time;
        }

        System.out.println("Total Waiting Time: " + waitingTime);
        System.out.println("Problem: Too many processes → long delays (Overload)");
    }


    public static void overloadSolution() {
        System.out.println("\n--- Overload Solution (Limit Load) ---");

        Queue<Process> q = new LinkedList<>();

        for (int i = 1; i <= 5; i++) {
            q.add(new Process("P" + i, 3));
        }

        int waitingTime = 0;
        int currentTime = 0;

        while (!q.isEmpty()) {
            Process p = q.poll();

            System.out.println("Running: " + p.name);

            waitingTime += currentTime;
            currentTime += p.time;
        }

        System.out.println("Total Waiting Time: " + waitingTime);
        System.out.println("Solution: Fewer processes → faster system");
    }


    public static void deadlockProblem() {
        System.out.println("\n--- Deadlock Problem ---");

        final Object A = new Object();
        final Object B = new Object();

        Thread t1 = new Thread(() -> {
            synchronized (A) {
                System.out.println("P1 got A");

                try { Thread.sleep(100); } catch (Exception e) {}

                System.out.println("P1 waiting for B");

                synchronized (B) {
                    System.out.println("P1 got B");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (B) {
                System.out.println("P2 got B");

                try { Thread.sleep(100); } catch (Exception e) {}

                System.out.println("P2 waiting for A");

                synchronized (A) {
                    System.out.println("P2 got A");
                }
            }
        });

        t1.start();
        t2.start();

        try { Thread.sleep(500); } catch (Exception e) {}

        System.out.println("Problem: Deadlock → system stuck");
    }


    public static void deadlockSolution() {
        System.out.println("\n--- Deadlock Solution (Resource Ordering) ---");

        final Object A = new Object();
        final Object B = new Object();

        Thread t1 = new Thread(() -> {
            synchronized (A) {
                System.out.println("P1 got A");

                synchronized (B) {
                    System.out.println("P1 got B");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (A) { 
                System.out.println("P2 got A");

                synchronized (B) {
                    System.out.println("P2 got B");
                }
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (Exception e) {}

        System.out.println("Solution: No deadlock (same lock order)");
    }

 
    public static void main(String[] args) {

       //starvationProblem();
       //starvationSolution();

        //overloadProblem();
        //overloadSolution();

        //deadlockProblem();
        deadlockSolution();
    }
}