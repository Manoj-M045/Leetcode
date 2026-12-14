class Solution:
    def replaceDigits(self, s: str) -> str:
        s=s.strip()
        arr=list(s)
        ss=['a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z']
        for i in range(1,len(arr)):
            if(i%2!=0):
                arr[i]=ss[ss.index(arr[i-1])+int(arr[i])]
        sss="".join(arr)
        return sss
        