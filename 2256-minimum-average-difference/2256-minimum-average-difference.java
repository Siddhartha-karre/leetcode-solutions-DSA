class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0L;
        for (int num : nums) sum += num;

        long prefixSum = 0L, minAvgDiff = Long.MAX_VALUE;
        int minIndex = -1;

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];
            long leftAvg = prefixSum / (i + 1);
            long rightAvg = (i < n - 1) ? (sum - prefixSum) / (n - i - 1) : 0;
            long avgDiff = Math.abs(leftAvg - rightAvg);

            if (avgDiff == 0) return i;
            if (avgDiff < minAvgDiff) {
                minAvgDiff = avgDiff;
                minIndex = i;
            }
        }
        return minIndex;
    }
}