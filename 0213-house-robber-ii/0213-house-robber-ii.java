class Solution {
    public int helper(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];
        Arrays.fill(dp,-1);
        
        dp[0] = nums[0];
        
        for(int i=1;i<n;i++){
            int pick = nums[i];
            if(i>1) pick += dp[i-2];
            int notPick = dp[i-1];
            dp[i] =  Math.max(pick,notPick);
        }
        return dp[n-1];
    }
    public int rob(int[] nums) {
        int n = nums.length;
        // List<Integer> temp = new ArrayList<>();
        // List<Integer> temp1 = new ArrayList<>();
        int[] temp = new int[n];
        int[] temp1 = new int[n];

        if(n==1) return nums[0];
        int j=0,k=0;
        for(int i=0;i<n;i++){
            if(i !=0) temp[j++] = nums[i];
            if(i != n-1) temp1[k++] = nums[i];
        }

        return Math.max(helper(temp),helper(temp1));
    }
}