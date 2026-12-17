class Solution {
    int minDist(int arr[], int x, int y) {
        int a = -1, b = -1;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == x) {
                a = i;
            }

            if (arr[i] == y) {
                b = i;
            }

            if (a != -1 && b != -1) {
                min = Math.min(min, Math.abs(a - b));
            }
        }

        if (min == Integer.MAX_VALUE)
            return -1;

        return min;
    }
}