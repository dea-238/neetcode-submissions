class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        seen=[]
        l=0
        res=0

        for r in range(len(s)):
            while s[r] in seen:
                seen.remove(s[l])
                l+=1
            seen.append(s[r])
            res=max(res, r-l+1)
        return res
        

        