class Solution {
    public boolean isMonotonic(int[] nums) {
        boolean is=true,ds=true;
        for(int i=0;i<nums.length-1;i++){
            if(!(nums[i]<=nums[i+1])){
                is=false;
            }
            if(!(nums[i]>=nums[i+1])){
                ds=false;
            }
        }
        return is||ds;
    }
}