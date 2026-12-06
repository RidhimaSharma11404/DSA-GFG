class Solution {
    static ArrayList<Integer> subarraySum(int[] arr, int target) {
        int left = 0;
        int right = 0;
        int sum = 0;

        while (right < arr.length) {
            sum += arr[right];

            while (sum > target && left <= right) {
                sum -= arr[left];
                left++;
            }

            if (sum == target && left <= right) {
                ArrayList<Integer> ans = new ArrayList<>();
                ans.add(left + 1);
                ans.add(right + 1);
                return ans;
            }

            right++;
        }

        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(-1);
        return ans;
    }
}