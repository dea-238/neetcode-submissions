class Solution {
    public void sortColors(int[] nums) {
        int n=nums.length;
        int[] count=new int[3];
        int k=0;
        for(int number:nums){
            count[number]++;
        }
        int index=0;
        for(int i=0;i<3;i++){
            while(count[i]>0){
                nums[index++]=i;
                count[i]--;
            }
        }
    }
}