class Solution {
    public int[] replaceElements(int[] arr) {
       int n=arr.length; 
        int r=-1;
        int[] m=new int[n];
        for(int i=arr.length-1;i>=0;i--){
            m[i]=r;
            r=Math.max(r,arr[i]);
        }
        return m;
    }
}