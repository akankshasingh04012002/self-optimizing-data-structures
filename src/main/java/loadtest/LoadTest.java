package loadtest;

import adaptive.AdaptiveList;
import baseline.ArrayListWrapper;

public class LoadTest {

    private static final int OPERATIONS = 1_000_000;

    public static void main(String[] args) {

        AdaptiveList<Integer> adaptive = new AdaptiveList<>();
        ArrayListWrapper<Integer> normal = new ArrayListWrapper<>();

        for (int i = 0; i < 10_000; i++) {
            adaptive.add(i);
            normal.add(i);
        }

        long adaptiveLatency = Metrics.measureLatency(() -> {
            for (int i = 0; i < OPERATIONS; i++) {
                adaptive.add(i);
            }
        });

        long normalLatency = Metrics.measureLatency(() -> {
            for (int i = 0; i < OPERATIONS; i++) {
                normal.add(i);
            }
        });

        System.out.println("Write Latency (Adaptive): " + adaptiveLatency);
        System.out.println("Write Latency (ArrayList): " + normalLatency);

        double adaptiveThroughput = Metrics.measureThroughput(() -> {
            for (int i = 0; i < OPERATIONS; i++) {
                adaptive.get(i % adaptive.size());
            }
        }, OPERATIONS);

        double normalThroughput = Metrics.measureThroughput(() -> {
            for (int i = 0; i < OPERATIONS; i++) {
                normal.get(i % normal.size());
            }
        }, OPERATIONS);

        System.out.println("Read Throughput (Adaptive): " + adaptiveThroughput);
        System.out.println("Read Throughput (ArrayList): " + normalThroughput);
    }
}
