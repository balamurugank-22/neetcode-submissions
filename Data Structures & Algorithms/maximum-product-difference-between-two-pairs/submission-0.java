class Solution {
    public int maxProductDifference(int[] nums) {
        int mx1=0,mx2=0,mn1=Integer.MAX_VALUE,mn2=Integer.MAX_VALUE;
        for(int i:nums){
            if(i>mx1){
             mx2=mx1;
             mx1=i;
            }else if(i>mx2){
                mx2=i;
            }
            if(i<mn1){
                mn2=mn1;
                mn1=i;
            }else if(i<mn2){
                mn2=i;
            }
        }
        return (mx1*mx2)-(mn1*mn2);

    }
}