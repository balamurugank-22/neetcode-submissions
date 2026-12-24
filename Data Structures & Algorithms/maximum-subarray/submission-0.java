class Solution {
    public int maxSubArray(int[] nums) {
        int c=0,r=nums[0];
        for(int i:nums){
            if(c<0){
                c=0;
            }
            c+=i;
            r=Math.max(r,c);
        }
        return r;
    }
}
