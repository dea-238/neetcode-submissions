class Solution {
    public int[] sortArray(int[] nums) {
        merge(nums,0,nums.length-1);
        return nums;       
    }
    public void merge(int[] nums, int left, int right){
        if(left<right){
            int mid=left+(right-left)/2;
            merge(nums,left,mid);
            merge(nums,mid+1,right);
            mergesort(nums,left,mid,right);
        }
    }
    public void mergesort(int[] nums, int left, int mid, int right){
        int[] temp= new int[right-left+1];
        int i=left;
        int j=mid+1;
        int k=0;
        while(i<=mid && j<=right){
            temp[k++]=(nums[i]<nums[j])?nums[i++]:nums[j++];
        }
        while(i<=mid) temp[k++]=nums[i++];
        while(j<=right) temp[k++]=nums[j++];

        for(int m=0;m<temp.length;m++){
            nums[left+m]=temp[m];
        }

    }
}