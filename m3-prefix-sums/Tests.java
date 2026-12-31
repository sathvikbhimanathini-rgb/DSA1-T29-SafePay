public class Tests {

    private static void check(int[] amounts, long target, long expected) {

        long brute = new BruteForce().count(amounts, target);
        long optimized = new PrefixSumHashing().count(amounts, target);

        if (brute != expected || optimized != expected) {
            throw new AssertionError("Test failed for target: " + target);
        }
    }

    public static void main(String[] args) {
        check(new int[]{1000, 2000, 3000, 4000, 2000}, 6000, 2);
        check(new int[]{1, 2, 3}, 3, 2);
        check(new int[]{1, 2, 3}, 100, 0);
        check(new int[]{}, 0, 0);
        check(new int[]{0, 0, 0}, 0, 6);
        check(new int[]{1, -1, 1}, 1, 3);
        check(new int[]{5000}, 5000, 1);

        System.out.println("All 7 test cases passed!");
    }
}
