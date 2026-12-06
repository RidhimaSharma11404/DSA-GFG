class Solution:
    def missingNum(self, arr: list[int]) -> int:
        # code here
        sum1=0
        sum2=0
        n=len(arr)
        for i in range(len(arr)):
            sum1+=arr[i]
        for i in range (1,n+2):
            sum2+=i
        missing=sum2-sum1
        return missing
            