class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> store= new HashSet<>();
        for(int n:nums){
            store.add(n);
        }
        int sum=0;
        for(int num:store){
            if(!store.contains(num-1)){
                int length=1;
                while(store.contains(num+length)){
                    length++;
                }
                sum=Math.max(sum,length);
            }
        }
    return sum;
    }
}
