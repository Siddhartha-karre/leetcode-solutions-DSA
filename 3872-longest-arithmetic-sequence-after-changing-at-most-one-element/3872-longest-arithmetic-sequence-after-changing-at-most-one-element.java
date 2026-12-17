class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[][] pre = new int[n][2];
        int ans = 1;
        pre[0][0] = 1;

        for(int i= 1; i<n; i++){
            int d = nums[i]-nums[i-1];

            if(i-1>0 && pre[i-1][1] == d){
                pre[i][0] = pre[i-1][0] + 1;
            }else{
                pre[i][0] = 2;
            }

            pre[i][1] = d;
            ans = Math.max(ans, pre[i][0]);
        }

        if(ans == n) return n;
        ans++;

        int[][] suff = new int[n][2];
        suff[n-1][0] = 1;

        for(int i=n-2; i>=0; i--){
            int d = nums[i+1]-nums[i];
            if(i<n-2 && suff[i+1][1] == d){
                suff[i][0] = suff[i+1][0]+1;
            }else{
                suff[i][0] = 2;
            }

            suff[i][1] = d;
        }

        for(int i=1; i<n-1; i++){
            int d = nums[i+1] - nums[i-1];

            if(d%2!=0) continue;
            d = d/2;

            if(d == pre[i-1][1]) ans = Math.max(ans, pre[i-1][0]+2);
            if(d == suff[i+1][1]) ans = Math.max(ans, suff[i+1][0]+2);
            if(d == pre[i-1][1] && d == suff[i+1][1]) 
                ans = Math.max(ans, suff[i+1][0]+pre[i-1][0]+1);
        }

        return ans;
    }
}