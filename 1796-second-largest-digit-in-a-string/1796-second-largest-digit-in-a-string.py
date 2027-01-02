class Solution:
    def secondHighest(self, s: str) -> int:
        arr=[]
        for i in s:
            if(i.isdigit()):
                arr.append(int(i))
        arrs=list(set(arr))
        arrs.sort(reverse=True)
        if(len(arrs)<2):
            return -1
        
        return arrs[1]
        