class Solution {
    public boolean isKSortedArray(int[] arr, int k) {
        int n = arr.length;

        int[] temp = arr.clone();

        Arrays.sort(temp);

        for (int i = 0; i < n; i++) {
            if (Math.abs(i - getIndex(arr, temp[i])) > k) {
                return false;
            }
        }

        return true;
    }

    public int getIndex(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
}