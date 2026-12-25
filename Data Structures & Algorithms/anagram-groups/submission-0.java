class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List> r=new HashMap<>();
        
        for(String s:strs){
            int[] f=new int[26];
            for(char i:s.toCharArray()){
                f[i-'a']++;
            }
            String k=Arrays.toString(f);
            r.putIfAbsent(k,new ArrayList());
            r.get(k).add(s);
        }
        return new ArrayList(r.values());
    }
}
