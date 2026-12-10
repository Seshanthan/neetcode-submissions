class Solution {
    public int maxProfit(int[] prices) {
        int cash=0;
        int hold=Integer.MIN_VALUE;
        int cash2daysago=0;
        for(int p:prices){
            int yestcash=cash;
            hold=Math.max(hold,cash2daysago-p);
            cash=Math.max(cash,hold+p);
            cash2daysago=yestcash;
        }
        return cash;
    }
}