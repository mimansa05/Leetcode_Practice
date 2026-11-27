class Solution {
    public boolean canPartition(int[] nums) {

        //can be solved using subset sum=k
        //each partition will have sum as sum/2

        int sum=0;
        for(int x:nums)
        {
            sum+=x;
        }
        int n=nums.length;
        int dp[][]=new int[n][sum/2 +1];
        for(int i=0;i<n;i++)
        {
            Arrays.fill(dp[i],-1);
        }
        if(sum%2!=0) return false;
        return solve(n-1,nums,n,sum/2,dp);
        
    }
    boolean solve(int ind,int[] nums,int n,int target,int dp[][])
    {
        if(target==0)
        {
            return true;
        }
        if(ind==0) return nums[ind]==target;
        if(dp[ind][target]!=-1) return dp[ind][target]==1;
        boolean take=false;
        boolean nottake=solve(ind-1,nums,n,target,dp);
        if(nums[ind]<=target)
        {
            take=solve(ind-1,nums,n,target-nums[ind],dp);
        }
        dp[ind][target]=take || nottake?1:0;
        return dp[ind][target]==1;
    }
}