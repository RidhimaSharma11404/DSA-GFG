class Solution:
    def maxProfit(self, prices):
        n = len(prices)

        prefix = [0] * n
        suffix = [0] * n

        prefix[0] = prices[0]

        for i in range(1, n):
            prefix[i] = min(prefix[i-1], prices[i])

        suffix[n-1] = prices[n-1]

        for i in range(n-2, -1, -1):
            suffix[i] = max(suffix[i+1], prices[i])

        ans = 0

        for i in range(n):
            ans = max(ans, suffix[i] - prefix[i])

        return ans