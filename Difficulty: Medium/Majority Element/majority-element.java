class Solution {
    int majorityElement(int arr[]) {
        // code here
        int n=arr.length;
        int count=0;
        int elem=0;
        for(int num:arr){
            if(count==0){
                elem=num;
                count=1;
            }else if(num==elem){
                count++;
            }else{
                count--;
            }
        }
        int freq=0;
        for(int num:arr){
            if(num==elem){
                freq++;
            }
        }
        if(freq>n/2){
            return elem;
        }else{
            return -1;
        }
    }
}