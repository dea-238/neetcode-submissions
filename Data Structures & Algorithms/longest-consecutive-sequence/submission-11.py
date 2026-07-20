class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        list=set(nums)
        longest=0
        for n in list:
            if (n-1) not in list:
                length=0
                while (n+length) in list:
                    length+=1
                longest=max(length,longest)
        return longest
        