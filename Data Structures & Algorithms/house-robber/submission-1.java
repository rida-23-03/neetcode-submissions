class Solution {
    public int f(int i,int[] nums,int[] dp){
        if(i>=nums.length) return 0;
        if(dp[i]!=-1) return dp[i];
        int rob=nums[i]+f(i+2,nums,dp);
        int notrob=0+f(i+1,nums,dp);
        return dp[i]=Math.max(rob,notrob);

    }
    public int rob(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n];
        Arrays.fill(dp,-1);
        return f(0,nums,dp);
    }
}
