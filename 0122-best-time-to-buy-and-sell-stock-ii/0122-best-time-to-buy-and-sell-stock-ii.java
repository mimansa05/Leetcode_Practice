class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        return(func(0,1,n,prices));
    }
    int func(int ind,int buy,int n,int[] prices)
    {
        int profit=0;
        if(ind==n) return 0;
        if(buy==1)
        {
            profit=Math.max(-prices[ind]+func(ind+1,0,n,prices),0+func(ind+1,1,n,prices));
        }
        else
        {
            profit=Math.max(prices[ind]+func(ind+1,1,n,prices),0+func(ind+1,0,n,prices));
        }
        return profit;
    }
}