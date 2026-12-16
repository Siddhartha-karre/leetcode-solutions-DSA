class Solution {
    public int longestSubarray(int[] nums) {
        int prevSubLen = 0;
        int i=0, n=nums.length, result = 0;

        while(i<n){
            int j = i;
            while(j+1<n && nums[j]<=nums[j+1]) j = j+1;
            int len = j-i+1;
            result = Math.max(result, Math.min(len+1, n));

            //Explore Merging Case:
            if(i>=2){
                boolean changeLeft = nums[i-2]<=nums[i];
                boolean changeRight =(i+1<n) && nums[i-1]<=nums[i+1];

                if(changeLeft || changeRight) result = Math.max(result, prevSubLen + len);
            }
            prevSubLen = len;
            i=j+1;
        }

        return result;
    }
}