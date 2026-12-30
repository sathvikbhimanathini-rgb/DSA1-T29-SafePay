// Each array position represents a separate transaction.
public class BruteForce {
    private long calls;

    public long count(int[] amounts, long target) {
        calls = 0;
        return search(amounts, 0, target);
    }

    private long search(int[] amounts, int i, long remaining) {
        calls++;
        if (i == amounts.length) {
            return remaining == 0 ? 1 : 0;
        }
        long take = search(amounts, i + 1, remaining - amounts[i]);
        long skip = search(amounts, i + 1, remaining);
        return Math.addExact(take, skip);
    }

    public long calls() {
        return calls;
    }
}
