class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashSet<Integer> uniques=new HashSet<>();
        int i=0;
        for(int j=0;j<nums.length;j++){
            if(j-i>k){
                uniques.remove(nums[i]);
                i++;
            }
            if(uniques.contains(nums[j])){
                return true;
            }
            uniques.add(nums[j]);
        }
        return false;
    }
}