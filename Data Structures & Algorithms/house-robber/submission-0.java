class Solution {
    int[] t;
    public int rob(int[] nums) {
        t=new int[nums.length+1];
        Arrays.fill(t,-1);
        return f(nums,0);
    }
    int f(int[] nums,int i){
        if(i>=nums.length) return 0;
        if(t[i]!=-1) return t[i];
        t[i]=Math.max(f(nums,i+1),nums[i]+f(nums,i+2));
        return t[i];
    }
}
