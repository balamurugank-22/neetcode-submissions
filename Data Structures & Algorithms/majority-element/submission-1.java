class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        int r=0,c=0;
        for(int i:nums){
            if(c==0)
            r=i;
            c+=(i==r)?1:-1;
        }
        return r;
    }
}