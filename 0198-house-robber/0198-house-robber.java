class Solution {
    public int solve(int idx,int[] nums,int[] dp){
        if(idx == 0){
            return nums[idx];
        }
        if(idx<0){
            return 0;
        }

        if(dp[idx] != -1){
            return dp[idx];
        }
        
        int take = nums[idx];
        if(idx>1){
            take += solve(idx-2,nums,dp);
        }
        int notTake = solve(idx-1,nums,dp);

        return dp[idx] = Math.max(take,notTake);
    }
    public int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp,-1);
        // return solve(n-1,nums,dp);

        dp[0] = nums[0];

        for(int i=1;i<n;i++){
            int take = nums[i];
            if(i>1){
                take += dp[i-2];
            }
            int notTake = dp[i-1];

            dp[i] = Math.max(take,notTake);
        }

        return dp[n-1];

    }
}