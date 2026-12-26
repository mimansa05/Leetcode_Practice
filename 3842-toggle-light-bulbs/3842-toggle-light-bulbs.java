class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans=new ArrayList<>();
        HashMap<Integer,Integer> hash=new HashMap<>();
        for(int x:bulbs)
        {
            hash.put(x,hash.getOrDefault(x,0)+1);
        }
        for(int key:hash.keySet())
        {
            if(hash.get(key)%2!=0) ans.add(key);
        }
        Collections.sort(ans);
        return ans;
    }
}