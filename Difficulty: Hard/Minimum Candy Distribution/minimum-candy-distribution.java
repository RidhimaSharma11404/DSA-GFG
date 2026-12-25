class Solution {
    public int minCandy(int ratings[]) {
        // code here
        int n=ratings.length;
        int []candy=new int[n];
        for(int i=0;i<n;i++){
            candy[i]=1;
        }
        for(int i=1;i<n;i++){
            if(ratings[i]>ratings[i-1]){
                candy[i]=candy[i-1]+1;
            }
        }
        for(int i=n-2;i>=0;i--){
            if(ratings[i]>ratings[i+1]){
                candy[i]=Math.max(candy[i],candy[i+1]+1);
            }
        }
        int mincandy=0;
        for(int num:candy){
            mincandy+=num;
        }
        return mincandy;
    }
}
