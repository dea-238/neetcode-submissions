class Solution {
    public int[] getConcatenation(int[] nums) {
        int len= nums.length;
        int n[] = new int[len*2];
        System.arraycopy(nums,0,n,0,len);
        System.arraycopy(nums,0,n,len,len);
        return n;
    }
}