class Solution {
    public int change(int amount, int[] coins) {
        int sum=0;
        for(int i:coins){
            sum+=i;
        }
        //if(sum<amount) return 0;
        int[] dp= new int[amount+1];
        dp[0]=1;
        for(int coin:coins){
            for(int i=coin;i<=amount;i++){
                dp[i]+=dp[i-coin];
            }
        }
        return dp[amount];
    }
}