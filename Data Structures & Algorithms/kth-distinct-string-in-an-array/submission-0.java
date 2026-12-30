class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> r=new HashMap<>();
        for(String s:arr){
            r.put(s,r.getOrDefault(s,0)+1);
        }
        
        for(String s:arr){
            if(r.get(s)==1){
                k--;
            }
            if(k==0) return s;
        }
        return "";
        
    }
}