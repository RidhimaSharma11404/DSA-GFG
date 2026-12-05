class Solution {
    public ArrayList<Integer> commonElements(int[] a, int[] b, int[] c) {
        
        // code here
        ArrayList<Integer>arr=new ArrayList<>();
        HashSet<Integer>s1=new HashSet<>();
        HashSet<Integer>s2=new HashSet<>();
        HashSet<Integer>s3=new HashSet<>();
        for(int num:a){
            s1.add(num);
        }
        for(int num:b){
            s2.add(num);
            
        }
        for(int num:c){
            s3.add(num);
        }
        ArrayList<Integer> ans = new ArrayList<>();
        for(int num:s1){
            if(s2.contains(num) && s3.contains(num)){
                ans.add(num);
                
            }
        }
        Collections.sort(ans);
        return ans;
        
        
    }
}