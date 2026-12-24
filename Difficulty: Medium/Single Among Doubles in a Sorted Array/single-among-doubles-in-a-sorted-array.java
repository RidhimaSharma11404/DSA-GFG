class Solution {
    int single(int[] arr) {
        // code here
        int n=arr.length;
        int xor=0;
        for(int num:arr){
            xor^=num;
        }
        return xor;
    }
}