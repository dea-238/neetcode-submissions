class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer> map= new HashMap<>();
        List<Integer>freq= new ArrayList<>();
        for(int n:nums){
            map.put(n, map.getOrDefault(n,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry: map.entrySet()){
            if(entry.getValue()>nums.length/3){
                freq.add(entry.getKey());
            }
        }

        return freq;
    }
}