class Solution {
    public int climbStairs(int n) {
        int[] t=new int[n+1];
        Arrays.fill(t,-1);
        return f(n,t);
    }

    public int f(int n,int[] t){
        if(n<=3) return n;
        if(t[n]!=-1)
            return t[n];
        t[n]=f(n-1,t)+f(n-2,t);
        return t[n];
    }
}