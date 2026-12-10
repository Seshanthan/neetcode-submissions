class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n=nums.length;
        int sum=0;
        for(int x:nums){
            sum+=x;
        } 
        if(sum<Math.abs(target)) return 0;
        if((sum+target)%2!=0) return 0;
        int sub=(sum+target)/2;
        int[] dp = new int[sub+1];
        dp[0]=1;
        for(int num:nums){
            for(int i=sub;i>=num;i--){
                dp[i]+=dp[i-num];
            }
        }
        return dp[sub];
        
    }
}