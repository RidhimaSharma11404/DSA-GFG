class Solution {
    String removeDuplicates(String s) {
        int n=s.length();
    
        Stack<Character>st=new Stack<>();
        for (char ch:s.toCharArray()){
            if(!st.contains(ch)){
                st.push(ch);
            }
        }
        StringBuilder ans=new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        return ans.reverse().toString();
    }
}
