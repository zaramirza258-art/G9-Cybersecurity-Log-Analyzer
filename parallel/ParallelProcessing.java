
import java.util.Random;

public class ParallelProcessing {

    static class LogProcessor extends Thread {

        int[] logs;
        int start, end;
        int suspiciousLogs = 0;

        LogProcessor(int[] logs, int start, int end) {
            this.logs = logs;
            this.start = start;
            this.end = end;
        }

        public void run() {
            for (int i = start; i < end; i++) {
                if (logs[i] > 90) {
                    suspiciousLogs++;
                }
            }
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        int totalLogs = 1000000;
        int numberOfThreads = 4;

        int[] logs = new int[totalLogs];
        Random random = new Random();

        for (int i = 0; i < totalLogs; i++) {
            logs[i] = random.nextInt(100);
        }

        LogProcessor[] threads =
                new LogProcessor[numberOfThreads];

        int chunkSize = totalLogs / numberOfThreads;

        long startTime = System.nanoTime();

        for (int i = 0; i < numberOfThreads; i++) {

            int start = i * chunkSize;
            int end = (i == numberOfThreads - 1)
                    ? totalLogs : start + chunkSize;

            threads[i] =
                    new LogProcessor(logs, start, end);

            threads[i].start();
        }

        int totalSuspiciousLogs = 0;

        for (LogProcessor thread : threads) {
            thread.join();
            totalSuspiciousLogs += thread.suspiciousLogs;
        }

        long endTime = System.nanoTime();

        double executionTime =
                (endTime - startTime) / 1_000_000.0;

        System.out.println("CYBERSECURITY LOG ANALYSIS");
        System.out.println("--------------------------");
        System.out.println("Total Logs: " + totalLogs);
        System.out.println("Suspicious Logs: "
                + totalSuspiciousLogs);
        System.out.println("Processing Type: Parallel");
        System.out.println("Number of Threads: "
                + numberOfThreads);
        System.out.println("Execution Time: "
                + executionTime + " ms");
    }
}
