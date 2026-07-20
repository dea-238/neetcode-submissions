class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numset= new HashSet<>();
        for(int n:nums){
            numset.add(n);
        }
        int longest=0;
        for(int n:nums){
            if(!numset.contains(n-1)){
                int len=1;
                while(numset.contains(n+len)){
                    len++;
                }
                longest=Math.max(longest,len);
            }
        }
        return longest;
    }
}
