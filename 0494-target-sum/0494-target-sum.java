class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        //same as s1-s2=target
        //totsum-s2-s2=d
        //count=(totsum-d)/2

        int n=nums.length;
        int totsum=0;
        for(int x:nums) totsum+=x;
        if(Math.abs(target) > totsum) return 0;
        if(totsum-target<0 || (totsum-target)%2!=0) return 0;
        int find=(totsum-target)/2;
        int dp[][]=new int[n][find+1];
        for(int i=0;i<n;i++)
        {
            Arrays.fill(dp[i],-1);
        }
        return solve(n-1,nums,find,dp);
    }
    int solve(int ind,int[] nums,int target,int dp[][])
    {
        if(ind==0)
        {
            if(nums[0]==0 && target==0) return 2;
            if(target==0 || nums[0]==target) return 1;
            return 0;
        }
        if(dp[ind][target]!=-1) return dp[ind][target];
        int nt=solve(ind-1,nums,target,dp);
        int take=0;
        if(nums[ind]<=target) take=solve(ind-1,nums,target-nums[ind],dp);
        return dp[ind][target]=take+nt;
    }
}