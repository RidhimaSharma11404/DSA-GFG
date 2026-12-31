class Solution {
    public static int kthLargest(int arr[], int k) {
        // code here
        PriorityQueue<Integer>pq=new PriorityQueue<>();
        for(int num:arr){
            pq.add(num);
            while(pq.size()>k){
                pq.poll();
            }
        }
        return pq.peek();
    }
}