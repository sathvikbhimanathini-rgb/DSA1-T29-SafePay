import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        int[] amounts = {1000, 2000, 3000, 4000, 2000};
        long target = 6000;

        if (args.length >= 1 && args[0].equals("csv")) {
            List<String> lines = Files.readAllLines(
                    Paths.get("data/transactions.csv"));

            amounts = new int[lines.size() - 1];
            target = args.length >= 2 ? Long.parseLong(args[1]) : 50000;

            for (int i = 1; i < lines.size(); i++) {
                String[] fields = lines.get(i).split(",");
                amounts[i - 1] = Integer.parseInt(fields[3].trim());
            }
        }

        BruteForce brute = new BruteForce();
        PrefixSumHashing optimized = new PrefixSumHashing();

        long start = System.nanoTime();
        long baseline = brute.count(amounts, target);
        long bruteTime = System.nanoTime() - start;

        start = System.nanoTime();
        long result = optimized.count(amounts, target);
        long optimizedTime = System.nanoTime() - start;

        if (baseline != result) {
            throw new AssertionError("Results do not match");
        }

        System.out.println("=== SafePay Module 3 ===");
        System.out.println("Transactions: " + amounts.length);
        System.out.println("Target: Rs. " + target);

        System.out.println("\nBrute Force");
        System.out.println("Matching sequences: " + baseline);
        System.out.println("Operations: " + brute.operations());
        System.out.println("Time: " + bruteTime + " ns");

        System.out.println("\nPrefix Sum + HashMap");
        System.out.println("Matching sequences: " + result);
        System.out.println("Operations: " + optimized.operations());
        System.out.println("Time: " + optimizedTime + " ns");
    }
}
