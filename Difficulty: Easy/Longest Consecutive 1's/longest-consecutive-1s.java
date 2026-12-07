class Solution {
    public static int maxConsecutiveOnes(int n) {
        // code here
        String s=Integer.toBinaryString(n);
        int max=0;
        int count=0;
        for(char ch:s.toCharArray()){
            if(ch=='1'){
                count++;
                max=Math.max(max,count);
            }else{
                count=0;
            }
        }
        return max;
    }
}
