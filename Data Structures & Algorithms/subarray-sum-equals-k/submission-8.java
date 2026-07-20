class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map= new HashMap<>();
        int cursum=0;
        int res=0;
        map.put(0,1);
        for(int n:nums){
            cursum+=n;
            int diff= cursum-k;
            res+=map.getOrDefault(diff,0);
            map.put(cursum,map.getOrDefault(cursum,0)+1);
        }
        return res;
        
    }
}