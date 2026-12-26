class Solution {
    public int tribonacci(int n) {
        int[] t=new int[n+1];
        Arrays.fill(t,-1);
        return f(n,t);
    }
    public int f(int n,int[] t){
        if(n==0) return 0;
        if(n==1||n==2) return 1;
        if(t[n]!=-1)
        return t[n];
        t[n]=f(n-1,t)+f(n-2,t)+f(n-3,t);
        return t[n];
    }
}