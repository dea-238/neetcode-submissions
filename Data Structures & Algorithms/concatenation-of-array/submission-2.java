class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] n=new int[nums.length*2];
        int len=nums.length;
        System.arraycopy(nums,0,n,0,len);
        System.arraycopy(nums,0,n,len,len);
        return n;
        
    }
}