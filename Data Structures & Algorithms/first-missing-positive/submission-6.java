class Solution {
    public int firstMissingPositive(int[] nums) {
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0){
                nums[i]=0;
            }
        }
        for(int i=0;i<nums.length;i++){
            int abs=Math.abs(nums[i]);
            if(abs>0 && abs<=nums.length){
                if(nums[abs-1]>0){
                    nums[abs-1]*=-1;
                }
                else if(nums[abs-1]==0){
                    nums[abs-1]=(nums.length+1)*-1;
                }
            }
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]>=0){
                return i+1;
            }
        }
        return nums.length+1;
    }
}