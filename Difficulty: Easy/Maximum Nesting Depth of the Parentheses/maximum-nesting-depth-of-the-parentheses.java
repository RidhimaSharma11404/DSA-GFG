class Solution {
    public static int maxDepth(String s) {
        // code here
        int n=s.length();
        int depth=0;
        int max=0;
        Stack<Integer>st=new Stack<>();
        for(char ch:s.toCharArray()){
            if(ch=='('){
                depth++;
                max=Math.max(depth,max);
            }else if(ch==')'){
                depth--;
            }
            
        }
        return max;
        
    }
}
