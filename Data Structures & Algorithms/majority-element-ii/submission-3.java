class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer> count=new HashMap<>();
        for(int n:nums){
            count.put(n,count.getOrDefault(n,0)+1);
        }
        List<Integer> list=new ArrayList<>();
        for(Map.Entry<Integer,Integer> entry: count.entrySet()){
            if(entry.getValue()>(nums.length/3)){
                list.add(entry.getKey());
            }
        }
        return list;
    }
}