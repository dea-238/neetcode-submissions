class Solution {
    private List<List<Integer>> res;
    private List<Integer> quad;

    public List<List<Integer>> fourSum(int[] nums, int target) {
        res=new ArrayList<>();
        quad=new ArrayList<>();
        Arrays.sort(nums);
        ksum(nums,4,0,(long)target);
        return res;   
    }

    private void ksum(int[] nums, int k, int start, long target){
        if(k==2){
            int l=start;
            int r=nums.length-1;

            while(l<r){
                long sum=nums[l]+nums[r];
                if(sum<target){
                    l++;
                }
                else if(sum>target){
                    r--;
                }
                else{
                    res.add(new ArrayList<>(quad));
                    res.get(res.size()-1).add(nums[l]);
                    res.get(res.size()-1).add(nums[r]);
                    l++;
                    r--;
                    while(l<r && nums[l]==nums[l-1])l++;
                    while(l<r && nums[r]==nums[r+1])r--;
                }
            }
            return;
        }
        for(int i=start; i<nums.length-k+1; i++){
            if(i>start && nums[i]==nums[i-1])continue;
            quad.add(nums[i]);
            ksum(nums,k-1,i+1,target-(long)nums[i]);
            quad.remove(quad.size()-1);
        }
    }
}