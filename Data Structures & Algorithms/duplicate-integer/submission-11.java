class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> duplicates= new HashSet<>();
        for(int n:nums){
            if(duplicates.contains(n)){
                return true;
            }
            duplicates.add(n);
        }
        return false;
    }
}