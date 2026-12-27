class Solution:
    def digitFrequencyScore(self, n: int) -> int:
        k=[]
        sum=0
        arr=[]
        while(n>0):
            arr.append(n%10)
            n=n//10
        s=set(arr)
        m=list(s)
        for i in m:
            k.append(arr.count(i))
        for i in range(len(m)):
            sum=sum+(m[i]*k[i])
        return sum
        