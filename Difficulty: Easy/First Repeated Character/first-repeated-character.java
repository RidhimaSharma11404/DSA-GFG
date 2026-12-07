class Solution {
    String firstRepChar(String s) {
        // code here
        int n=s.length();
        StringBuilder ans=new StringBuilder();
        HashSet<Character>set=new HashSet<>();
        for(char ch:s.toCharArray()){
            if(set.contains(ch)){
                ans.append(ch);
                return ans.toString();
                
            }
            set.add(ch);
            
            
        }
        ans.append(-1);
        return ans.toString();
    }
}