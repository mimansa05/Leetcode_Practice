
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long rsum = 0;
        for (int x : nums) rsum += x;

        long lsum = 0;
        long mdif = Long.MAX_VALUE;
        int ind = 0;

        for (int i = 0; i < n; i++) {
            lsum += nums[i];
            rsum -= nums[i];

            long lavg = lsum / (i + 1);
            long ravg = i == n - 1 ? 0 : rsum / (n - i - 1);

            long dif = Math.abs(lavg - ravg);

            if (dif < mdif) {
                mdif = dif;
                ind = i;
            }
        }

        return ind;
    }
}
