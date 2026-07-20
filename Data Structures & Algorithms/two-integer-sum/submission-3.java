class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> val=new HashMap<>();

        for(int i=0; i<nums.length;i++){
            int n=nums[i];
            int diff=target-n;
            if(val.containsKey(diff)){
                return new int[]{ val.get(diff),i };
            }
            val.put(n,i);
        }
        
        return new int[]{};
        
    }
}
