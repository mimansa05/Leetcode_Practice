
class Solution {
    public boolean isMatch(String s, String p) {
        int n = s.length();
        int m = p.length();

        int dp[][] = new int[n+1][m+1];

        for(int x[] : dp) {
            Arrays.fill(x, -1);
        }

        return solve(n-1, m-1, s, p, dp) == 1;
    }

    int solve(int i, int j, String s, String p, int dp[][]) {

        if(i < 0 && j < 0) return 1;
        if(j < 0) return 0;

        if(i < 0) {
            for(int k = 0; k <= j; k++) {
                if(p.charAt(k) != '*') return 0;
            }
            return 1;
        }

        if(dp[i][j] != -1) return dp[i][j];

        if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?') {
            return dp[i][j] = solve(i-1, j-1, s, p, dp);
        }

        if(p.charAt(j) == '*') {
            int a = solve(i-1, j, s, p, dp);
            int b = solve(i, j-1, s, p, dp);

            return dp[i][j] = (a == 1 || b == 1) ? 1 : 0;
        }

        return dp[i][j] = 0;
    }
}
