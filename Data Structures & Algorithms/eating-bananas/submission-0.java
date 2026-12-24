class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l=1,r=(int) 1e9;
        while(l<r){
            int m=(l+r)>>1;
            long s=0;
            for(int i:piles){
                s+=(i+m-1)/m;
            }
            if(s<=h){
                r=m;
            }else{
                l=m+1;
            }
        }
        return r;
    }
}
