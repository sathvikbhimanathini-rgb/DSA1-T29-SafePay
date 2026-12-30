public class Tests {
    private static void check(String label, int[] amounts, long target, long expected) {
        long brute = new BruteForce().count(amounts, target);
        long pruned = new Backtracking().count(amounts, target);
        if (brute != expected || pruned != expected) {
            throw new AssertionError(label + ": expected " + expected
                    + ", brute=" + brute + ", pruned=" + pruned);
        }
        System.out.println("PASS " + label + " -> " + expected);
    }

    public static void run() {
        check("empty", new int[]{}, 100, 0);
        check("empty subset", new int[]{}, 0, 1);
        check("single match", new int[]{100}, 100, 1);
        check("no match", new int[]{20, 30, 40}, 100, 0);
        check("separate equal transfers", new int[]{50, 50, 50}, 100, 3);
        check("zero transfer", new int[]{100, 0}, 100, 2);
        check("overshoot", new int[]{120, 40, 60}, 100, 1);
        check("large sum", new int[]{2000000000, 2000000000}, 4000000000L, 1);
        System.out.println("All tests passed.");
    }
}
