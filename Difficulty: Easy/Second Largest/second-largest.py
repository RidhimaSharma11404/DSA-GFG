class Solution:
    def getSecondLargest(self, arr):
        # code here
        first=arr[0]
        second=-1
        for num in arr:
            if num>first:
                second=first
                first=num
                
            elif num<first and num>second:
                second=num
        return second