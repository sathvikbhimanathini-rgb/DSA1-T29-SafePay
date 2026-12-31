public class BruteForce {
    private long operations;

    public long count(int[] amounts, long target) {
        operations = 0;
        long result = 0;

        for (int i = 0; i < amounts.length; i++) {
            long sum = 0;

            for (int j = i; j < amounts.length; j++) {
                sum += amounts[j];
                operations++;

                if (sum == target) {
                    result++;
                }
            }
        }

        return result;
    }

    public long operations() {
        return operations;
    }
}
