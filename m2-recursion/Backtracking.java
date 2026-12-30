// For non-negative transfers, all possible future sums lie in [0, suffix[i]].
public class Backtracking {
    private long calls;

    public long count(int[] amounts, long target) {
        calls = 0;
        long[] suffix = new long[amounts.length + 1];
        for (int i = amounts.length - 1; i >= 0; i--) {
            if (amounts[i] < 0) {
                throw new IllegalArgumentException("Use non-negative transfer amounts");
            }
            suffix[i] = suffix[i + 1] + amounts[i];
        }
        return search(amounts, 0, target, suffix);
    }

    private long search(int[] amounts, int i, long remaining, long[] suffix) {
        calls++;
        if (remaining < 0 || remaining > suffix[i]) {
            return 0;
        }
        if (i == amounts.length) {
            return remaining == 0 ? 1 : 0;
        }
        // Even if remaining is zero, a later zero can be taken or skipped.
        long take = search(amounts, i + 1, remaining - amounts[i], suffix);
        long skip = search(amounts, i + 1, remaining, suffix);
        return Math.addExact(take, skip);
    }

    public long calls() {
        return calls;
    }
}
