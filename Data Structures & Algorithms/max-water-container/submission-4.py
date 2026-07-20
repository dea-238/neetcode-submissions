class Solution:
    def maxArea(self, heights: List[int]) -> int:
        l=0
        r=len(heights)-1
        water=0

        for n in heights:
            height=min(heights[r],heights[l])
            area=height*(r-l)
            water=max(area,water)
            if heights[l]<=heights[r]:
                l+=1
            else:
                r-=1
        
        return water

            
        