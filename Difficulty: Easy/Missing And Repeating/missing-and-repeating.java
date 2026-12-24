class Solution {

    ArrayList<Integer> findTwoElement(int arr[]) {
        int repeating = repeating(arr);
        int missing = missing(arr, repeating);

        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(repeating);
        ans.add(missing);

        return ans;
    }

    int repeating(int[] arr) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            if (set.contains(num)) {
                return num;
            }
            set.add(num);
        }

        return -1;
    }

    int missing(int[] arr, int repeating) {
        long n = arr.length;
        long expected = n * (n + 1) / 2;
        long sum = 0;

        for (int num : arr) {
            sum += num;
        }

        return (int)(expected - sum + repeating);
    }
}