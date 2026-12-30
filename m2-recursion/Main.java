public class Main {
    private static final int[] EXAMPLE = {20, 30, 50, 40, 10, 60};
    private static final long TARGET = 100;

    public static void main(String[] args) {
        BruteForce brute = new BruteForce();
        Backtracking pruned = new Backtracking();
        long baseline = brute.count(EXAMPLE, TARGET);
        long result = pruned.count(EXAMPLE, TARGET);
        if (baseline != 5 || result != 5) {
            throw new AssertionError("Expected 5, got " + baseline + " and " + result);
        }
        if (args.length == 0) {
            System.out.println(result);
            return;
        }
        if (args[0].equals("test")) {
            System.out.println("Worked example: " + result);
            System.out.println("Brute-force calls: " + brute.calls());
            System.out.println("Pruned calls: " + pruned.calls());
            Tests.run();
        } else if (args[0].equals("count") && args.length >= 2) {
            // Use the team's generated transfer amounts in the same units as the target.
            long target = Long.parseLong(args[1]);
            int[] amounts = new int[args.length - 2];
            for (int i = 0; i < amounts.length; i++) {
                amounts[i] = Integer.parseInt(args[i + 2]);
            }
            System.out.println(pruned.count(amounts, target));
        } else {
            throw new IllegalArgumentException("Use Main, Main test or Main count TARGET AMOUNTS...");
        }
    }
}
