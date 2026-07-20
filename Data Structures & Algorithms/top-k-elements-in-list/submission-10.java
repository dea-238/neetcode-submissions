class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map= new HashMap<>();
        List<Integer>[] freq=new ArrayList[nums.length+1];
        for(int n:nums){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        for(int i=0;i<freq.length;i++){
            freq[i]=new ArrayList<>();
        }
        for(Map.Entry<Integer,Integer> entry: map.entrySet()){
            freq[entry.getValue()].add(entry.getKey());
        }
        int idx=0;
        int[] res=new int[k];
        for(int i=freq.length-1; i>=0 && idx<k; i-- ){
            for(int n:freq[i]){
                res[idx++]=n;
                if(idx==k){
                    return res;
                }
            }
        }
        return new int[]{};
    }
}
