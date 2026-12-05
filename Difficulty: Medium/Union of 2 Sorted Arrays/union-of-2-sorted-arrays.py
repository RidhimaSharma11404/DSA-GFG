class Solution:
    def findUnion(self, a, b):
        # code here 
        st=set()
        for num in a:
            st.add(num)
        for num in b:
            st.add(num)
        return sorted(st)