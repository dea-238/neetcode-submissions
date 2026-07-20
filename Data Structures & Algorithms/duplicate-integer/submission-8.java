class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> uniques= new HashSet<>();
        for(int n: nums){
            if(uniques.contains(n)){
                return true;
            }
            uniques.add(n);
        }
        return false;
    }
}