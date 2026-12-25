class Solution {
    public boolean areIsomorphic(String s1, String s2) {
        // code here
        if(s1.length()!=s2.length()){
            return false;
        }
        int n=s1.length();
        int []maps=new int[256];
        int []mapt=new int[256];
        for(int i=0;i<n;i++){
            char c1=s1.charAt(i);
            char c2=s2.charAt(i);
            if(maps[c1]!=mapt[c2]){
                return false;
            }
            maps[c1]=i+1;
            mapt[c2]=i+1;
            
        }
        return true;
        
    }
}