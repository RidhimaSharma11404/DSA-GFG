class Solution:
    def maxProduct(self, arr):
        maxi = arr[0]
        mini = arr[0]
        ans = arr[0]

        for i in range(1, len(arr)):
            if arr[i] < 0:
                temp = maxi
                maxi = mini
                mini = temp

            maxi = max(arr[i], arr[i] * maxi)
            mini = min(arr[i], arr[i] * mini)

            ans = max(ans, maxi)

        return ans