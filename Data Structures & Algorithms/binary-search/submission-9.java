class Solution {
    public int search(int[] nums, int target) {
        int i=0;
        int j=nums.length;
        while(i<j){
            int mid=i+(j-i)/2;
            if(target==nums[mid]){
                return mid;
            }
            else if(target<nums[mid]){
                j--;
            }
            else{
                i++;
            }
        }
        return -1;
    }
}
