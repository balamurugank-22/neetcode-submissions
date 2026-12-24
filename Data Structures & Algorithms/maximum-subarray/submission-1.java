class Solution {
    public int maxSubArray(int[] nums) {
        int c=0,r=nums[0];
        for(int i:nums){
            
            c+=i;
            r=Math.max(r,c);
            if(c<0){
                c=0;
            }
        }
        return r;
    }
}
