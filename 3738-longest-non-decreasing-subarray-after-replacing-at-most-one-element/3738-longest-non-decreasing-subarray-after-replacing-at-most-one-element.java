class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n == 1)
            return 1;
        int[] prefix = new int[n], suffix = new int[n];

        prefix[0] = 1;
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                prefix[i] = 1 + prefix[i - 1];
            } else {
                prefix[i] = 1;
            }
        }

        suffix[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1])
                suffix[i] = 1 + suffix[i + 1];
            else
                suffix[i] = 1;
        }

        int max = Math.max(suffix[0], prefix[0]);

        for(int i=0; i<n; i++) max = Math.max(max, Math.max(prefix[i], suffix[i]));

        for(int i=0; i<n; i++){
            int left = (i-1>=0)? prefix[i-1]: 0;
            int right = (i+1<=n-1) ? suffix[i+1] : 0;

            if(i>0 && i<n-1 && nums[i-1]<=nums[i+1]) max = Math.max(max, left+right+1);
            else max = Math.max(max, Math.max(left, right)+1);
        }

        return max;
    }
}