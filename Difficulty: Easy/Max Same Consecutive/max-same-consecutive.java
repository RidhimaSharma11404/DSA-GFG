import java.util.*;
class Solution {
    public int maxConsecBits(int[] arr) {
        // code here
        int n=arr.length;
        int count1=0;
        int count2=0;
        int maxcount1=0;
        int maxcount2=0;
        for(int i=0;i<n;i++){
            if(arr[i]==1){
                count1++;
                maxcount1=Math.max(maxcount1,count1);
            }else{
                count1=0;
                
            }
        }
        for(int i=0;i<n;i++){
            if(arr[i]==0){
                count2++;
                maxcount2=Math.max(maxcount2,count2);
            }else{
                count2=0;
            }
        }
        return Math.max(maxcount1,maxcount2);
    }
}
