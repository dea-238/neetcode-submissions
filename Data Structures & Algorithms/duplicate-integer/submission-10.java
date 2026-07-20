class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> u= new HashSet<>();
        for(int n:nums){
            if(u.contains(n)){
                return true;
            }
            u.add(n);
        }
        return false;
    }
}