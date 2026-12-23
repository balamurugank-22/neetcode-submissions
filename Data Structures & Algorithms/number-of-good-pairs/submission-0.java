class Solution {
    public int numIdenticalPairs(int[] nums) {
        Map<Integer,Integer> c=new HashMap<>();
        int r=0;
        for(int i:nums){
            r+=c.getOrDefault(i,0);
            c.put(i,c.getOrDefault(i,0)+1);
        }
        return r;
    }
}