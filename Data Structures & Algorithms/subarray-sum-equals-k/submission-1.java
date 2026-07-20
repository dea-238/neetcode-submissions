class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer,Integer> map= new HashMap<>();
        map.put(0,1);
        int res=0;
        int cursum=0;
        for(int n:nums){
            cursum+=n;
            int diff=cursum-k;
            res+=map.getOrDefault(diff,0);
            map.put(cursum, map.getOrDefault(cursum,0)+1);
        }
        return res;
    }
}