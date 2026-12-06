class Solution {
    public String compressString(String s) {
        // code here
        int n=s.length();
        int index=0;
        s=s.toLowerCase();
        int left=0;
        int right=0;
        int count=0;
        StringBuilder str= new StringBuilder();
        for(;right<n;right++){
            if(s.charAt(left)==s.charAt(right)){
                count++;
            }
            else{
                str.append(s.charAt(left));
                str.append(count);
                count=1;
                left=right;
            }
        }
        
        str.append(s.charAt(left));
        str.append(count);
        return str.toString();
    }
}