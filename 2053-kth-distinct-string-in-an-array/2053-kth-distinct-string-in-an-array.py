class Solution:
    def kthDistinct(self, arr: list[str], k: int) -> str:
        n=[]
        for i in arr:
            if(arr.count(i)==1):
                n.append(i)
        if(len(n)<k):
            return ""
        else:
            return n[k-1]
