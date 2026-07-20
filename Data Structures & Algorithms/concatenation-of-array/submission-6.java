class Solution {
    public int[] getConcatenation(int[] nums) {
        int len=nums.length;
        int[] n=new int[len*2];
        int i=0;
        for(int k=0;k<len*2;k++){
            n[k]=nums[i];
            if(i==len-1){
                i=0;
            }
            else{
                i++;
            }
        }
        return n;
    }
}