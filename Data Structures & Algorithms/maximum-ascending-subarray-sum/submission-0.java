class Solution {
    public int maxAscendingSum(int[] nums) {
        int cs=nums[0],ms=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]<=nums[i-1]){
                cs=0;
            }
            cs+=nums[i];
            ms=Math.max(cs,ms);
        }
        return ms;
    }
}