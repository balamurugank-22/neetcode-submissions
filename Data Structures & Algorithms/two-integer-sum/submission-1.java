class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        Arrays.sort(nums);
        int l=0,r=n-1;
        while(l<r){
            int m=nums[l]+nums[r];
            if(m==target){
                return new int[]{l,r};
            }else if(m<target){
                l++;
            }else{
                r--;
            }
        }
        return new int[]{};
    }
}
