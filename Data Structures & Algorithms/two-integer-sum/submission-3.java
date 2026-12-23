class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> r=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int n=nums[i];
            int d=target-n;
            if(r.containsKey(d)){
                return new int[]{r.get(d),i};
            }
            r.put(n,i);
        }
        return new int[]{};
    }
}
