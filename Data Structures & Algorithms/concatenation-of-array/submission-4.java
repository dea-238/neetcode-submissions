class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int[] cpy=new int[n*2];
        System.arraycopy(nums,0,cpy,0,n);
        System.arraycopy(nums,0,cpy,n,n);
        return cpy;
    }
}