class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n=numbers.length,l=0,r=n-1;
        while(l<r){
            int m=numbers[l]+numbers[r];
            if(m==target){
                return new int[]{l+1,r+1};
            }if(m<target){
                l++;
            }else{
                r--;
            }
        }
        return new int[]{0,0};
    }
}
