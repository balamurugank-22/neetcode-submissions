class Solution {
    public boolean isValid(String s) {
        Map<Character,Character> r=new HashMap<>(3);
        r.put(')','(');
        r.put(']','[');
        r.put('}','{');
        Stack<Character> stk=new Stack<>();
        for(char c:s.toCharArray()){
            if(r.containsKey(c)){
                if(!stk.isEmpty()&&stk.peek()==r.get(c)){
                    stk.pop();
                }else{
                    return false;
                }
            }
            else{
                stk.push(c);
            }
        }
        return stk.isEmpty();
    }
}
