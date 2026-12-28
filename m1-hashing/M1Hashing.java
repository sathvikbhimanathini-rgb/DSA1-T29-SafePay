import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.HashSet;

public class M1Hashing {

    static final int MAX_RANGE = 1_000_000;

    static class Result {

        int repeats;
        int distinct;
        Integer firstRepeat;
        long operations;

        void record(int id, boolean seen) {

            if (seen) {
                if (firstRepeat == null) {
                    firstRepeat = id;
                }
                repeats++;
            } else {
                distinct++;
            }
        }

        public String toString() {
            return "repeats=" + repeats
                + ", distinct=" + distinct
                + ", first repeat="
                + (firstRepeat == null ? "none" : firstRepeat);
        }
    }

    // Approach 1: Brute Force
    static Result bruteForce(int[] ids) {

        Result result = new Result();

        for (int i = 0; i < ids.length; i++) {

            boolean seen = false;

            for (int j = 0; j < i; j++) {

                result.operations++;

                if (ids[i] == ids[j]) {
                    seen = true;
                    break;
                }
            }

            result.record(ids[i], seen);
        }

        return result;
    }

    // Approach 2: Count Array
    static Result countArray(int[] ids) {

        Result result = new Result();

        if (ids.length == 0) return result;

        int min = ids[0];
        int max = ids[0];

        for (int id : ids) {
            min = Math.min(min, id);
            max = Math.max(max, id);
        }

        long range = (long) max - min + 1;

        if (range > MAX_RANGE) {
            throw new IllegalArgumentException(
                "ID range too large; use hashMap instead."
            );
        }

        int[] counts = new int[(int) range];

        for (int id : ids) {

            int index = id - min;

            result.operations++;

            result.record(id, counts[index] > 0);

            counts[index]++;
        }

        return result;
    }

    // Approach 3: HashMap
    static Result hashMap(int[] ids) {

        Result result = new Result();

        HashMap<Integer, Integer> counts = new HashMap<>();

        for (int id : ids) {

            result.operations++;

            int previous = counts.getOrDefault(id, 0);

            result.record(id, previous > 0);

            counts.put(id, previous + 1);
        }

        return result;
    }

    // Verify individual results
    static void check(Result result, String expected) {

        if (!result.toString().equals(expected)) {

            throw new AssertionError(
                "Expected: " + expected
                + " | Actual: " + result
            );
        }
    }

    // Compare all three implementations
    static void test(int[] ids, String expected) {

        check(bruteForce(ids), expected);
        check(countArray(ids), expected);
        check(hashMap(ids), expected);
    }

    // Automated test cases
    static void runTests() {

        // Official worked example
        test(
            new int[]{7001, 7002, 7003, 7002, 7004, 7002},
            "repeats=2, distinct=4, first repeat=7002"
        );

        // Empty array
        test(
            new int[]{},
            "repeats=0, distinct=0, first repeat=none"
        );

        // Single transaction
        test(
            new int[]{7},
            "repeats=0, distinct=1, first repeat=none"
        );

        // All unique transactions
        test(
            new int[]{1, 2, 3},
            "repeats=0, distinct=3, first repeat=none"
        );

        // All transactions repeated
        test(
            new int[]{5, 5, 5},
            "repeats=2, distinct=1, first repeat=5"
        );

        // Negative IDs
        test(
            new int[]{-3, 2, -3},
            "repeats=1, distinct=2, first repeat=-3"
        );

        // Extreme integer values
        int[] large = {
            Integer.MIN_VALUE,
            Integer.MAX_VALUE,
            Integer.MIN_VALUE
        };

        String expected =
            "repeats=1, distinct=2, first repeat=-2147483648";

        check(bruteForce(large), expected);
        check(hashMap(large), expected);

        try {

            countArray(large);

            throw new AssertionError(
                "Expected range rejection"
            );

        } catch (IllegalArgumentException expectedException) {

            // Prevents allocation of an excessively large array.
        }

        System.out.println("All M1 tests passed!");
    }

    // Performance comparison using doubling experiment
    static void benchmark() {

        System.out.println(
            "\nSize\tBrute comparisons\tArray checks\tHashMap checks"
        );

        for (int n = 100; n <= 1600; n *= 2) {

            int[] ids = new int[n];

            for (int i = 0; i < n; i++) {
                ids[i] = 7001 + i;
            }

            System.out.printf(
                "%d\t%d\t\t\t%d\t\t%d%n",
                n,
                bruteForce(ids).operations,
                countArray(ids).operations,
                hashMap(ids).operations
            );
        }
    }

    // Analyze the existing transactions.csv file
    static void analyzeCSV(String path) throws IOException {

        HashSet<String> seenIds = new HashSet<>();

        HashMap<String, String> seenPayments =
            new HashMap<>();

        int total = 0;
        int repeatedIds = 0;
        int repeatedPayments = 0;

        String firstRepeatedId = "none";

        try (BufferedReader reader =
                 Files.newBufferedReader(Paths.get(path))) {

            String header = reader.readLine();

            if (!"TransactionID,Sender,Receiver,Amount,Timestamp"
                    .equals(header)) {

                throw new IOException("Unexpected CSV header");
            }

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String[] fields = line.split(",", -1);

                if (fields.length != 5) {

                    throw new IOException(
                        "Invalid transaction row: " + line
                    );
                }

                total++;

                String id = fields[0];

                // Check for duplicate transaction IDs
                if (!seenIds.add(id)) {

                    if (repeatedIds == 0) {
                        firstRepeatedId = id;
                    }

                    repeatedIds++;
                }

                // Check for identical payment details
                String payment =
                    fields[1] + ","
                    + fields[2] + ","
                    + fields[3] + ","
                    + fields[4];

                String original =
                    seenPayments.putIfAbsent(payment, id);

                if (original != null) {

                    repeatedPayments++;

                    System.out.println(
                        "Repeated payment details: "
                        + original + " and " + id
                    );
                }
            }
        }

        System.out.println("Transactions: " + total);

        System.out.println(
            "repeats=" + repeatedIds
            + ", distinct=" + seenIds.size()
            + ", first repeat=" + firstRepeatedId
        );

        System.out.println(
            "Repeated payment details: " + repeatedPayments
        );
    }

    // Main method
    public static void main(String[] args) throws IOException {

        int[] ids = {
            7001, 7002, 7003, 7002, 7004, 7002
        };

        System.out.println(countArray(ids));

        runTests();

        benchmark();

        if (args.length > 0) {

            System.out.println("\nCSV analysis:");

            analyzeCSV(args[0]);
        }
    }
}