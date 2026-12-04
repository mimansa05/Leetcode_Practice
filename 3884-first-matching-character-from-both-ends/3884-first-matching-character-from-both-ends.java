class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        int mini=(int)1e9;
        for(int i=0;i<n;i++)
        {
            char ch=s.charAt(i);
            if(ch==s.charAt(n-i-1))
            {
                mini=Math.min(mini,i);
            }
        }
        return mini==(int)1e9?-1:mini;
    }
}