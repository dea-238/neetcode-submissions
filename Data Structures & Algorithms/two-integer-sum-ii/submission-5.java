class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i=0;
        int j=nums.length-1;
        while(i<j){
            if(target==nums[i]+nums[j]){
                return new int[]{i+1,j+1};
            }
            else if(target>(nums[i]+nums[j])){
                i++;
            }
            else{
                j--;
            }
        }
        return new int[]{};
    }
}
