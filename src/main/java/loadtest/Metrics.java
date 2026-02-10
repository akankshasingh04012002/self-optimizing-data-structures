package loadtest;

public class Metrics {

    public static long measureLatency(Runnable task) {
        long start = System.nanoTime();
        task.run();
        return System.nanoTime() - start;
    }

    public static double measureThroughput(Runnable task, int operations) {
        long start = System.nanoTime();
        task.run();
        long end = System.nanoTime();
        return operations / ((end - start) / 1_000_000_000.0);
    }
}
