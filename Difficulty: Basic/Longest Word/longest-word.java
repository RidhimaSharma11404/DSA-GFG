class Solution {
    public String longest(String[] arr) {
        int max = 0;
        String ans = "";

        for(int i = 0; i < arr.length; i++) {
            if(arr[i].length() > max) {
                max = arr[i].length();
                ans = arr[i];
            }
        }

        return ans;
    }
}