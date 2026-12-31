import java.util.HashMap;

public class PrefixSumHashing {
    private long operations;

    public long count(int[] amounts, long target) {
        operations = 0;
        HashMap<Long, Long> map = new HashMap<>();

        map.put(0L, 1L);

        long prefixSum = 0;
        long result = 0;

        for (int amount : amounts) {
            prefixSum += amount;
            operations++;

            result += map.getOrDefault(prefixSum - target, 0L);

            map.put(prefixSum,
                    map.getOrDefault(prefixSum, 0L) + 1);
        }

        return result;
    }

    public long operations() {
        return operations;
    }
}
