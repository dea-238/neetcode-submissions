class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> duplicate= new HashSet<>();
        int l=0;
        for(int r=0;r<nums.length;r++){
            if(r-l>k){
                duplicate.remove(nums[l]);
                l++;
            }
            if(duplicate.contains(nums[r])){
                return true;
            }
            duplicate.add(nums[r]);
        }
        return false;
    }
}