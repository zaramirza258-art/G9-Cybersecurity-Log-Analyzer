
import java.util.Random;

public class SerialProcessing {

    public static void main(String[] args) {

        int totalLogs = 1000000;
        int suspiciousLogs = 0;

        Random random = new Random();

        int[] logs = new int[totalLogs];

        // Generate sample log data
        for (int i = 0; i < totalLogs; i++) {
            logs[i] = random.nextInt(100);
        }

        // Start timer
        long startTime = System.nanoTime();

        // Serial processing
        for (int i = 0; i < totalLogs; i++) {

            if (logs[i] > 90) {
                suspiciousLogs++;
            }
        }

        // Stop timer
        long endTime = System.nanoTime();

        double executionTime =
                (endTime - startTime) / 1_000_000.0;

        System.out.println("CYBERSECURITY LOG ANALYSIS");
        System.out.println("--------------------------");
        System.out.println("Total Logs: " + totalLogs);
        System.out.println("Suspicious Logs: " + suspiciousLogs);
        System.out.println("Processing Type: Serial");
        System.out.println("Execution Time: "
                + executionTime + " ms");
    }
}
