class Solution {
    public int trap(int[] heights) {
        if (heights == null || heights.length == 0) {
            return 0;
        }
        int i=0;
        int j=heights.length-1;
        int maxLeft=heights[i];
        int maxRight=heights[j];
        int res=0;
        while(i<j){
            if(maxLeft<maxRight){
                i++;
                maxLeft=Math.max(maxLeft, heights[i]);
                res+=maxLeft-heights[i];
            }
            else{
                j--;
                maxRight=Math.max(maxRight, heights[j]);
                res+=maxRight-heights[j];
            }
        }
        return res;
    }
}
